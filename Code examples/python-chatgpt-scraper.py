import os
import time

import requests

API = 'https://webapi.oxylabs.io'
HEADERS = {'Authorization': f"Bearer {os.environ['OXYLABS_WEB_API_KEY']}"}

# Structure payload.
payload = {
    'query': 'best supplements for better sleep',
    'search': True,
    'location': 'US',
    'output': ['json'],
}

# Submit the job.
job = requests.post(f'{API}/v1/async/scrape/chatgpt', headers=HEADERS, json=payload, timeout=60)
job.raise_for_status()
job_id = job.json()['metadata']['request_id']

# Poll with a GET request until the job is no longer pending.
while True:
    result = requests.get(f'{API}/v1/async/scrape/{job_id}', headers=HEADERS, timeout=60).json()
    if result['state'] != 'pending':
        break
    time.sleep(10)

# Print the ChatGPT answer as Markdown.
print(result['results'][0]['json']['markdown_text'])
