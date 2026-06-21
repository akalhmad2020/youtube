package com.ahmed.youtubevideosearch

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.ahmed.youtubevideosearch.databinding.ActivityMainBinding
import com.ahmed.youtubevideosearch.model.YouTubeResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var videoAdapter: VideoAdapter
    private val videoList = mutableListOf<com.ahmed.youtubevideosearch.model.VideoItem>()

    private val apiKey = "AIzaSyDzk_6BEHT7dWm79oiVoYUeVClX7v8Y"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSearchAction()
    }

    private fun setupRecyclerView() {
        videoAdapter = VideoAdapter(videoList)
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = videoAdapter
        }
    }

    private fun setupSearchAction() {
        binding.btnSearch.setOnClickListener {
            val query = binding.etQuery.text.toString().trim()
            if (query.isEmpty()) {
                binding.etQuery.error = "Please enter a search term"
                return@setOnClickListener
            }
            searchVideos(query)
        }
    }

    private fun searchVideos(query: String) {
        showLoading(true)
        hideError()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://www.googleapis.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(YouTubeApiService::class.java)
        apiService.searchVideos(query = query, apiKey = apiKey)
            .enqueue(object : Callback<YouTubeResponse> {
                override fun onResponse(
                    call: Call<YouTubeResponse>,
                    response: Response<YouTubeResponse>
                ) {
                    showLoading(false)

                    if (response.isSuccessful) {
                        val items = response.body()?.items ?: emptyList()
                        videoList.clear()
                        videoList.addAll(items)
                        videoAdapter.notifyDataSetChanged()

                        if (items.isEmpty()) {
                            showError("No results found")
                        }
                    } else {
                        showError("API error: ${response.code()} - ${response.message()}")
                    }
                }

                override fun onFailure(call: Call<YouTubeResponse>, t: Throwable) {
                    showLoading(false)
                    showError("Network error: ${t.localizedMessage}")
                    Toast.makeText(this@MainActivity, "Request failed", Toast.LENGTH_SHORT).show()
                }
            })
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }

    private fun showError(message: String) {
        binding.tvError.text = message
        binding.tvError.visibility = View.VISIBLE
    }

    private fun hideError() {
        binding.tvError.visibility = View.GONE
    }
}
