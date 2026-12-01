# ChatGPT Scraper

[![Oxylabs promo code](https://github.com/oxylabs/chatgpt-scraper/blob/main/6-ChatGPT-Scraper.png)](https://oxylabs.io/products/scraper-api/serp/chatgpt?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&utm_campaign=banner&groupid=877)

<p align="left">
  <a href="https://oxylabs.io/?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&utm_campaign=banner&groupid=877"><img src="https://img.shields.io/badge/%F0%9F%9A%80_Get_Started-FF6B35?style=for-the-badge" alt="Get started"></a>
  <a href="https://developers.oxylabs.io/products/web-api?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&utm_campaign=banner&groupid=877"><img src="https://img.shields.io/badge/%F0%9F%93%9A_Documentation-4A90E2?style=for-the-badge" alt="Documentation"></a>
  <a href="https://dashboard.oxylabs.io/?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&utm_campaign=banner&groupid=877"><img src="https://img.shields.io/badge/%F0%9F%93%8A_Dashboard-2EA44F?style=for-the-badge" alt="Dashboard"></a>
  <a href="https://discord.gg/Pds3gBmKMH"><img src="https://img.shields.io/badge/%F0%9F%92%AC_Discord-5865F2?style=for-the-badge" alt="Discord"></a>
  <a href="https://www.youtube.com/@oxylabs"><img src="https://img.shields.io/badge/%E2%96%B6%EF%B8%8F_YouTube-FF0000?style=for-the-badge" alt="YouTube"></a>
</p>
The [ChatGPT Scraper](https://oxylabs.io/products/scraper-api/serp/chatgpt?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&groupid=877) by Oxylabs allows you to send prompts to ChatGPT and automatically collect both conversational responses and structured metadata. You can use the [Web Scraper API](https://oxylabs.io/products/scraper-api?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&groupid=877) with ChatGPT for SEO monitoring, AI response analysis, and brand presence tracking. It provides parsed, ready-to-use JSON output without the need to manage proxies and browsers, or avoid server-side defense systems.


## How it works

You can gather ChatGPT scraper response results by simply providing a prompt and valid Web Scraper API credentials. Once authenticated, you can make a simple POST request to the API as shown below.

> [!TIP]
> To evaluate our products before purchasing, you may request a free trial by submitting an inquiry. Free trials are subject to approval and involve no upfront commitment.

### Request sample (Python)

```python
import requests
from pprint import pprint

# Structure payload.
payload = {
    'source': 'chatgpt',
    'prompt': 'best supplements for better sleep',
    'parse': True,
    'geo_location': "United States",
    'callback_url': "https://your-server.com/oxylabs-callback"
}

# Get response.
response = requests.request(
    'POST',
    'https://data.oxylabs.io/v1/queries',
    auth=('USERNAME', 'PASSWORD'),
    json=payload,
)

# Print prettified response to stdout.
pprint(response.json())
```
You can find code examples for other programming languages [**here**](https://github.com/oxylabs/chatgpt-scraper/tree/main/Code%20examples).


### Request parameters

| Parameter          | Description                                        | Default Value |
|--------------------|----------------------------------------------------|---------------|
| `source` (mandatory) | Sets the scraper target. Use `chatgpt`.            | –             |
| `prompt` (mandatory) | Promp to ChatGPT (max 4000 characters). | – |
| `search`             | Set to true for web search.                        | `false`       |
| `geo_location`       | Specify a country to route the request from.       | –             |
| `parse`              | Set to `true` for structured JSON results.            | `false`       |
| `callback_url`       | URL to your callback endpoint.                     | –             |
| `browser_instructions`       | Optional custom browser instructions when rendering JavaScript. [More info](https://developers.oxylabs.io/products/web-scraper-api/features/js-rendering-and-browser-control?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&groupid=877#browser-instructions). | –             |


### Output samples

**HTML example:**

![HTML Example](image.png)

This is a structured JSON snippet of the response output:

```json
{
  "results": [
    {
      "job_id": "7470033199733683201",
      "status_code": 200,
      "url": "https://chatgpt.com/?model=auto",
      "content": {
        "prompt": "best supplements for better sleep",
        "llm_model": "gpt-5-5",
        "response_text": "If you're looking for supplements with the best evidence for improving sleep, I'd rank them roughly like this: 1. Magnesium glycinate Best all-around starting point for many people ...",
        "markdown_text": "If you're looking for supplements with the best evidence for improving sleep, I'd rank them roughly like this:\n\n### 1. Magnesium glycinate\n\n**Best all-around starting point for many people**\n\n* ...",
        "markdown_json": [
          {
            "type": "paragraph",
            "children": [
              {
                "type": "text",
                "raw": "If you're looking for supplements with the best evidence for improving sleep, I'd rank them roughly like this:"
              }
            ]
          },
          {
            "type": "blank_line"
          },
          ...
        ],
        "citations": [
          {
            "title": "Best Sleep Supplements: Evidence-Based Gui | Holistic Health",
            "url": "https://holistic.health/journal/best-sleep-supplements-beyond-melatonin?utm_source=chatgpt.com",
            "text": "Holistic Health",
            "description": "May 26, 2026"
          },
          {
            "title": "Natural Sleep Aids: Which Are the Most Effective?",
            "url": "https://www.sleepfoundation.org/sleep-aids/natural-sleep-aids?utm_source=chatgpt.com",
            "text": "sleepfoundation.org",
            "description": "July 14, 2025 — NATURAL SLEEP AIDS: WHICH ARE THE MOST EFFECTIVE?  Updated July 15, 2025  Written by Lucy Bryan ...",
            "section": "more"
          },
          {
            "title": "Do Magnesium Sleep Drinks Really Work? What the Science Says",
            "url": "https://www.health.com/magnesium-drink-before-bed-11920427?utm_source=chatgpt.com",
            "text": "Health",
            "description": "Magnesium sleep drinks are beverages containing powdered magnesium and often calming ingredients like herbs or amino acids..."
          },
          ...
        ],
        "search_queries": [
          "best supplements for sleep evidence melatonin magnesium valerian 2025"
        ],
        "parse_status_code": 12000
      }
    }
  ]
}
```
You can find the full [output example file](output-chatgpt-scraper.json) in this repository.

Alternatively, you can extract the data in the Markdown format for easier data integration workflows involving AI tools.

**Note:** The composition of elements may vary depending on whether the query was made from a desktop or mobile device.


### JSON output structure

All LLM targets return the same top-level job and results[] envelope. See the [documentation](https://developers.oxylabs.io/api-targets/llms-and-ai?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&groupid=877) for the full metadata reference.

The following table show ChatGPT-specific `results[].content` fields:

**Note:** The number of items and fields for a specific result type may vary depending on the submitted prompt.

| Key Name | Description | Type |
|---|---|---|
| `prompt` | Submitted prompt to generate result. | string |
| `response_text` | Plain-text response from ChatGPT. | string |
| `markdown_text` | ChatGPT response as Markdown. | string |
| `markdown_json` | Structured JSON representation of the Markdown response. Each item contains `type` and `children`. | array |
| * `citations` | List of response source citations. Objects contain `title`, `url`, `text`, `description`, and `section`. | array |
| * `links` | List of objects for inline source link details: `url` and `text`. | array |
| * `shopping_products` | List of products ChatGPT recommends, as shown on the product cards in the answer. Objects contain `title`, `url` (link to the product page), `price`, `price_str`, `currency`, `merchant` (the store selling the product), `badge` (ChatGPT's label for the product, e.g. "Best overall"), `description` (ChatGPT's description of the product), `thumbnail`, `image_page_title` and `image_page_url` (title and URL of the web page the card image comes from, which may be a different store than `merchant`), `rating` (the product's star rating from the store listing), `citations`, and `offers`. Fields that ChatGPT does not show for a product are not returned. | array |
| * `shopping_products.offers` | Merchant offers for the product. ChatGPT usually lists one store per product. Objects contain `merchant`, `price`, `price_str`, `currency`, `url`, and `details` (availability and delivery details, as displayed). | array |
| * `shopping_products.citations` | Sources ChatGPT cites for the product. Objects contain `source` (the website or publication name), `title`, and `url`. | array |
| * `ads` | Ad details containing `url`, `title`, `image_url`, `description`, and an `advertiser_info` object. | array |
| * `ads.advertiser_info` | Object with advertiser `url`, `name`, and `image_data`. | object |
| `raw_response` | Raw streamed response from ChatGPT, one line per item. | array of strings |
| `parse_status_code` | `12000` – successful. Otherwise, parser failed to extract some or all structured fields. | integer |

\* – conditional, returned only when content is in the LLM's response.

[![Oxylabs promo code](https://github.com/oxylabs/chatgpt-scraper/blob/main/Github%20repositories%20banner%20v1%402x.png)](https://oxylabs.io/web-api-early-access?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&utm_campaign=banner&groupid=877)

## Practical use cases

This ChatGPT scraper API opens a wide range of opportunities for developers and data-focused teams.

1. **Building AI training datasets:** Collect diverse, real-world conversational data at scale for training or fine-tuning Large Language Models (LLMs).  
2. **SEO & competitor analysis:** Monitor how competitors' brands and keywords are represented in AI-generated search results.  
3. **Brand presence management:** Track your brand mentions and content rankings to optimize your visibility strategies.  


## Why choose Oxylabs?

- **Maintenance-free:** Our API handles all the infrastructure, from proxy management to IP rotation and bot traffic management systems. This means you don't need to spend engineering time on maintenance or adapting to website changes.  
- **High success rates:** Built on our industry-leading infrastructure, the API ensures a high degree of reliability and a consistent data flow for all your scraping tasks.  
- **Advanced features:** The API utilizes Custom Browser Instructions for a headless browser to emulate real user behavior, automatically handles CAPTCHAs, and offers geo-targeting to retrieve localized responses.  


## FAQ

### Is scraping ChatGPT legal?  
The legality of using ChatGPT scrapers depends on the way it is done and the applicable jurisdiction. While Oxylabs provides the infrastructure to collect publicly available or user-submitted data from ChatGPT, it is the responsibility of the user to ensure compliance with OpenAI’s Terms of Service and local regulations.  

### What’s the ChatGPT prompt size limit?  
The maximum prompt length supported by the ChatGPT Scraper is 4,000 symbols. If your use case requires handling longer inputs, consider splitting the text into smaller chunks and sending multiple sequential requests.  


## Learn more

For a deeper dive into available parameters, advanced integrations, and additional examples, check out the [ChatGPT Scraper documentation](https://developers.oxylabs.io/api-targets/llms-and-ai/chatgpt?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&groupid=877).


## Contact us

If you have questions or need support, reach out to us at support@oxylabs.io, or through live chat, accessible via [Oxylabs Dashboard](https://dashboard.oxylabs.io/en/?utm_source=github&utm_medium=referral&utm_content=chatgpt-scraper&groupid=877), or join our [Discord community](https://discord.gg/Pds3gBmKMH). For enterprise-related inquiries, contact your dedicated account manager.
