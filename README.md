# LLM Mobile App

This is a basic Android application that uses a local LLM to query a JSON file of vendors.

## Setup

1.  **Download the model files:**
    The model files (`gemma-3-270m-it-int8.litertlm` and `gemma-3-270m-it-int8.task`) are not included in this repository. You will need to download them from the [Google AI Edge documentation](https://ai.google.dev/edge/mediapipe/solutions/genai/llm_inference/android#download_a_model).

2.  **Place the model files on your device:**
    You need to push the model files to your Android device. You can do this using the Android Debug Bridge (adb).

    ```bash
    adb shell mkdir -p /data/local/tmp/llm/
    adb push path/to/your/gemma-3-270m-it-int8.task /data/local/tmp/llm/gemma-3-270m-it-int8.task
    ```

3.  **Update the model path:**
    The path to the model is hardcoded in the `MainActivity.kt` file. If you place the model in a different location, you will need to update the path in the `setupLlmInference()` function.

    ```kotlin
    private fun setupLlmInference() {
        val options = LlmInferenceOptions.builder()
            .setModelPath("/data/local/tmp/llm/gemma-3-270m-it-int8.task") // This path needs to be updated based on where the model is stored
            .build()
        llmInference = LlmInference.createFromOptions(this, options)
    }
    ```

4.  **Build and run the app:**
    You can now build and run the app on your Android device.
