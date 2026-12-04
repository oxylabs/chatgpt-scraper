package main

import (
	"bytes"
	"encoding/json"
	"fmt"
	"net/http"
	"os"
	"time"
)

const api = "https://webapi.oxylabs.io"

type jobResult struct {
	State   string `json:"state"`
	Results []struct {
		JSON struct {
			MarkdownText string `json:"markdown_text"`
		} `json:"json"`
	} `json:"results"`
	Metadata struct {
		RequestID string `json:"request_id"`
	} `json:"metadata"`
}

func call(method, url string, body []byte) (jobResult, error) {
	var result jobResult
	request, err := http.NewRequest(method, url, bytes.NewBuffer(body))
	if err != nil {
		return result, err
	}
	request.Header.Set("Authorization", "Bearer "+os.Getenv("OXYLABS_WEB_API_KEY"))
	request.Header.Set("Content-Type", "application/json")

	response, err := http.DefaultClient.Do(request)
	if err != nil {
		return result, err
	}
	defer response.Body.Close()
	err = json.NewDecoder(response.Body).Decode(&result)
	return result, err
}

func main() {
	payload, _ := json.Marshal(map[string]interface{}{
		"query":    "best supplements for better sleep",
		"search":   true,
		"location": "US",
		"output":   []string{"json"},
	})

	// Submit the job.
	job, err := call("POST", api+"/v1/async/scrape/chatgpt", payload)
	if err != nil {
		fmt.Println("Error:", err)
		return
	}

	// Poll until the job is no longer pending.
	result := job
	for result.State == "pending" {
		time.Sleep(10 * time.Second)
		result, err = call("GET", api+"/v1/async/scrape/"+job.Metadata.RequestID, nil)
		if err != nil {
			fmt.Println("Error:", err)
			return
		}
	}

	// Print the ChatGPT answer as Markdown.
	if len(result.Results) > 0 {
		fmt.Println(result.Results[0].JSON.MarkdownText)
	} else {
		fmt.Println("Job finished with state:", result.State)
	}
}
