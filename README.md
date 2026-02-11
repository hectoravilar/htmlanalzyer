# HtmlAnalyzer

A Java application that analyzes HTML content from a URL and finds the deepest nested text element.
**Author:** Hector Avila da Rosa

## Description

HtmlAnalyzer fetches HTML content from a given URL and identifies the text that appears at the deepest nesting level within the HTML structure. It also validates HTML structure for proper tag matching.

## Requirements

- Java 17
- Internet connection (for fetching remote HTML)

## Compilation

```bash
javac HtmlAnalyzer.java
```

## Usage

```bash
java HtmlAnalyzer <URL>
```

### Example

```bash
java HtmlAnalyzer https://example.com
```

## Output

The application outputs one of the following:
- The text content at the deepest nesting level
- `malformed HTML` if the HTML structure is invalid
- An exception if the URL is malformed or HTML content is empty

## Error Handling

The application throws exceptions in the following cases:
- `IllegalArgumentException`: No URL argument provided or malformed URL
- `RuntimeException`: Empty HTML content

## Implementation Details

- Fetches HTML line by line from the provided URL
- Tracks nesting depth using a stack-based approach
- Validates matching opening and closing tags
- Ignores empty lines in the HTML content
- Includes Javadoc comments for all methods
