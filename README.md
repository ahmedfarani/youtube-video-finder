# YouTube Video Finder

An Android application built with Java that allows users to search for YouTube videos using the YouTube Data API v3.

The application retrieves video information through HTTP requests, processes JSON responses, and displays the results in a RecyclerView with support for sorting and filtering.

## Features

- Search for YouTube videos using keywords.
- Display up to 10 videos per search.
- Display video information including:
    - Video title
    - Description
    - Publish time
    - Channel name
    - Thumbnail image
- Load and cache thumbnail images using Glide.
- Display a loading indicator while fetching data.
- Validate search input and network connectivity.
- Handle network failures, empty results, and API errors.
- Automatically refresh results when sorting or filtering options change after the initial search.

## Sorting and Filtering

### Sorting Options

| Option | Description |
|--------|-------------|
| Relevance | Display the most relevant videos |
| Most Viewed | Sort videos by view count |
| Highest Rated | Sort videos by rating |
| Newest | Display the most recently published videos |

### Duration Filters

| Option | Description |
|--------|-------------|
| Any Duration | Include all video durations |
| Short | Less than 4 minutes |
| Medium | Between 4 and 20 minutes |
| Long | More than 20 minutes |

## Technologies and Libraries

| Technology | Purpose |
|------------|---------|
| Java | Application development |
| XML | User interface design |
| ViewBinding | Accessing UI components |
| RecyclerView | Displaying video results |
| OkHttp | Performing HTTP requests |
| Glide | Loading and caching images |
| AsyncTask | Performing background operations |
| JSON | Parsing API responses |
| YouTube Data API v3 | Retrieving video information |
| Material Design | UI components and user feedback |

## Project Structure

```text
app/src/main/
├── java/com/example/youtubevideofinder/
│   ├── MainActivity.java
│   ├── Video.java
│   ├── VideoAdapter.java
│   ├── NetworkUtils.java
│   └── FetchVideo.java
├── res/
│   ├── layout/
│   │   ├── activity_main.xml
│   │   └── video_item.xml
│   └── values/
│       └── strings.xml
└── AndroidManifest.xml
```

## Main Components

| Class | Responsibility |
|-------|----------------|
| MainActivity | Handles user interaction, search queries, sorting, and filtering |
| Video | Represents video information |
| VideoAdapter | Binds video data to RecyclerView items |
| NetworkUtils | Builds and executes YouTube API requests |
| FetchVideo | Fetches data asynchronously and parses JSON responses |

## Getting Started

### Prerequisites

- Android Studio
- Android SDK 37
- Android device or emulator running Android 7.0 (API 24) or higher
- Internet connection
- Valid YouTube Data API v3 key

### 1. Clone the Repository

```bash
git clone https://github.com/ahmedfarani/youtube-video-finder.git
```

### 2. Open the Project

Open the cloned project in Android Studio and allow Gradle to synchronize.

### 3. Configure the API Key

1. Open the [Google Cloud Console](https://console.cloud.google.com/).
2. Create or select a project.
3. Enable YouTube Data API v3.
4. Generate an API key.
5. Open the `local.properties` file in the project root.
6. Add the following property:

```properties
YOUTUBE_API_KEY=YOUR_API_KEY
```

Replace `YOUR_API_KEY` with your actual API key.

The API key is loaded through Gradle and accessed using BuildConfig.

Keep your API key private and exclude `local.properties` from version control.

### 4. Run the Application

- Sync the project with Gradle.
- Connect an Android device or start an emulator.
- Click Run in Android Studio.
- Enter a search query and press Search.

## API Integration

The application uses the following YouTube Data API endpoint:

```text
https://www.googleapis.com/youtube/v3/search
```

### Request Parameters

| Parameter | Description |
|-----------|-------------|
| part | Retrieves snippet information |
| type | Restricts search results to videos |
| q | User search query |
| order | Selected sorting option |
| videoDuration | Selected duration filter |
| maxResults | Maximum number of results per request |
| key | YouTube API key |

[YouTube Data API Documentation](https://developers.google.com/youtube/v3/docs/search/list)

## Error Handling

The application handles the following scenarios:

- Empty search queries.
- Missing internet connection.
- Network request failures.
- Invalid or missing API keys.
- API access restrictions and quota errors.
- Empty search results.
- JSON parsing errors.

User feedback is provided through input validation, Snackbar messages, and a ProgressBar.

## Academic Information

- **University:** Al-Aqsa University
- **Course:** Mobile App Development 2
- **Assignment:** Assignment 2 – YouTube Video Search App
- **Instructor:** Eng. Ibrahim O. Kaware

## Author

**Ahmed Mohammed Farani**

- [GitHub](https://github.com/ahmedfarani)
- [LinkedIn](https://www.linkedin.com/in/ahmed-farani)