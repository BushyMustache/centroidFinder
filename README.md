# Centroid Finder
This app lets you find the largest group of pixels (centroid) using a combination of color and threshold fields. You can then process the video to get a .csv of the coordinates of that centroid.

<img src="centroid-finder.gif" width="600" alt="App Demo"> 

# Current Limitations
- Video resolution is limited to 1080p
- Processing may be slow with longer/larger videos
- Video processing is fastest with videos 720p and below
- To reprocess a video, you must restart the browser
- Videos cannot be deleted from the frontend, you must go into the `core/server/sampleInput` folder to delete videos

# How to setup 
This program uses two programs seperate programs that utilize a backend and frontend with a framework called ffmpeg.
- Frontend - https://github.com/BushyMustache/centroidFinderFrontend
- Backend - https://github.com/BushyMustache/centroidFinder
- FFmpeg instructions will be provided in the next step

## FFmpeg download and setup (Mac and Linux)
- Visit the following website https://ffmpeg.org/download.html
- On the FFmpeg site, download the latest stable build for Mac or Linux
- Export zip to your preferred path

## FFmpeg download and setup (Windows)
- Visit the following website https://ffmpeg.org/download.html
- On the FFmpeg site, select gyan.dev
- Download the `ffmpeg-git-essentials.7z` version 
- Export zip to your preferred path

## Backend setup (centroid-finder)
- In the root directory, create a `.env` file
- In the .env file, add:
  - `FFMPEG_PATH=ffmpeg.exe`
  - `JAVA_PATH=java`
- For `FFMPEG_PATH`, make sure to set the path after = to your specific ffmpeg.exe path
- In a new terminal, run `cd core/server`
- Then, run `npm i` to initialize the project

## Frontend setup (centroidFinderFrontend)
- In a new terminal, run `npm i` to initialize the project

## How to run the program after setup
- In the frontend, run `npm run dev` in a new terminal
- In the backend, run `cd core/server`, then `npm run dev` in a new terminal
- The program is hosted locally here: http://localhost:5173/

# Navigating the webapp
## Homepage 
- The homepage lists all uploaded videos
- To upload a video:
  - Select the `Upload Video` button on the top right
  - A popup of your file directory will appear
  - Choose a video that you want to binarize
- You can select a video by clicking on its thumbnail or video name
- A sample video has been provided

## Video Preview Page
- ### Visual Elements
  - Original Image
  - Binarized Preview

- ### Controls:
  - Video Timestamp Selector
  - Color Replacement Controls
  - Binarization Controls
  - Video Processing Button
  - Back to Videos Button

- ### Color Replacement
  - This allows you to change the color of your subject before binarizing
    - This process is optional and is mostly for fine tuning 
  - Enable the Color Replacement Controls by selecting the checkbox
  - Select your subject be clicking directly in the original image
    - The subject and similar objects will automatically turn green
  - If another color is easier to view, you may change the replacement color by clicking on the replacement color box
  - Slowly change the replacement threshold until your subject is the main subject colored
  - You can then set your binarizing controls in the next section

- ### Binarizing a Video
  - To understand the Color Replacement function, please skip to the next section
  - Use the color picker to select the object you want to track
  - If the object is not on screen, you can move the Time slider until it appears in the thumbnail
  - Once you select your object with the color picker, move the threshold slider until the object is the main subject highlighted in white
  - A red dot will be on the white subject to represent the largest centroid
  - Once you have set the color and threshold, select `Process Video`
  - Once processed, the csv is stored in the backend. You may also download and save your csv to your desired location
