package com.example.llmapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import com.google.mediapipe.tasks.genai.llminference.LlmInference.LlmInferenceOptions
import java.io.BufferedReader
import java.io.InputStreamReader

class MainActivity : AppCompatActivity() {

    private lateinit var queryEditText: EditText
    private lateinit var submitButton: Button
    private lateinit var resultTextView: TextView
    private lateinit var llmInference: LlmInference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        queryEditText = findViewById(R.id.queryEditText)
        submitButton = findViewById(R.id.submitButton)
        resultTextView = findViewById(R.id.resultTextView)

        // It is recommended to initialize the LlmInference in a background thread.
        // For simplicity, this is done on the main thread.
        setupLlmInference()

        submitButton.setOnClickListener {
            val query = queryEditText.text.toString()
            if (query.isNotEmpty()) {
                val vendorsJson = readVendorsJson()
                val prompt = """
                    Here is a list of vendors in JSON format:
                    $vendorsJson

                    Please answer the following question based on the vendor data:
                    $query
                """.trimIndent()

                // It is recommended to run the generation in a background thread.
                // For simplicity, this is done on the main thread.
                val result = llmInference.generateResponse(prompt)
                resultTextView.text = result
            }
        }
    }

    private fun setupLlmInference() {
        val options = LlmInferenceOptions.builder()
            .setModelPath("/data/local/tmp/llm/gemma-3-270m-it-int8.task") // This path needs to be updated based on where the model is stored
            .build()
        llmInference = LlmInference.createFromOptions(this, options)
    }

    private fun readVendorsJson(): String {
        val inputStream = assets.open("vendors.json")
        val bufferedReader = BufferedReader(InputStreamReader(inputStream))
        return bufferedReader.use { it.readText() }
    }
}
