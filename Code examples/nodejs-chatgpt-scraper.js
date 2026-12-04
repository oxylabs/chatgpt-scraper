// Requires Node.js 18 or later (built-in fetch).
const API = "https://webapi.oxylabs.io";
const headers = {
    Authorization: `Bearer ${process.env.OXYLABS_WEB_API_KEY}`,
    "Content-Type": "application/json",
};

const payload = {
    query: "best supplements for better sleep",
    search: true,
    location: "US",
    output: ["json"],
};

const sleep = (ms) => new Promise((resolve) => setTimeout(resolve, ms));

async function main() {
    // Submit the job.
    const job = await fetch(`${API}/v1/async/scrape/chatgpt`, {
        method: "POST",
        headers,
        body: JSON.stringify(payload),
    });
    if (!job.ok) throw new Error(`Submit failed: ${job.status}`);
    const jobId = (await job.json()).metadata.request_id;

    // Poll until the job is no longer pending.
    let result;
    do {
        await sleep(10000);
        const response = await fetch(`${API}/v1/async/scrape/${jobId}`, { headers });
        result = await response.json();
    } while (result.state === "pending");

    // Print the ChatGPT answer as Markdown.
    console.log(result.results[0].json.markdown_text);
}

main().catch((error) => console.error("Error:", error));
