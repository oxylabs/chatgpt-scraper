using System;
using System.Net.Http;
using System.Net.Http.Json;
using System.Text.Json;
using System.Threading.Tasks;

namespace OxyApi
{
    class Program
    {
        const string Api = "https://webapi.oxylabs.io";

        static async Task Main()
        {
            var client = new HttpClient();
            client.DefaultRequestHeaders.Add(
                "Authorization", "Bearer " + Environment.GetEnvironmentVariable("OXYLABS_WEB_API_KEY"));

            var parameters = new
            {
                query = "best supplements for better sleep",
                search = true,
                location = "US",
                output = new[] { "json" }
            };

            // Submit the job.
            var submit = await client.PostAsJsonAsync($"{Api}/v1/async/scrape/chatgpt", parameters);
            submit.EnsureSuccessStatusCode();
            using var job = JsonDocument.Parse(await submit.Content.ReadAsStringAsync());
            var jobId = job.RootElement.GetProperty("metadata").GetProperty("request_id").GetString();

            // Poll until the job is no longer pending.
            JsonDocument result;
            do
            {
                await Task.Delay(10_000);
                result = JsonDocument.Parse(await client.GetStringAsync($"{Api}/v1/async/scrape/{jobId}"));
            } while (result.RootElement.GetProperty("state").GetString() == "pending");

            // Print the ChatGPT answer as Markdown.
            var answer = result.RootElement.GetProperty("results")[0].GetProperty("json");
            Console.WriteLine(answer.GetProperty("markdown_text").GetString());
        }
    }
}
