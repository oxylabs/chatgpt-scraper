# 1. Submit the job. The response contains the job ID in metadata.request_id.
curl 'https://webapi.oxylabs.io/v1/async/scrape/chatgpt' \
  -H "Authorization: Bearer $OXYLABS_WEB_API_KEY" \
  -H 'Content-Type: application/json' \
  -d '{
        "query": "best supplements for better sleep",
        "search": true,
        "location": "US",
        "output": ["json"]
    }'

# 2. Collect the result. Repeat until "state" is no longer "pending".
curl 'https://webapi.oxylabs.io/v1/async/scrape/REQUEST_ID' \
  -H "Authorization: Bearer $OXYLABS_WEB_API_KEY"
