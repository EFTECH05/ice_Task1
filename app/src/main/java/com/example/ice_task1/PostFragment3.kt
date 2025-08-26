package com.example.ice_task1

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.ice_task1.databinding.FragmentPost3Binding
import com.google.gson.Gson
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PostFragment3 : Fragment() {

    private var _binding: FragmentPost3Binding? = null
    private val binding get() = _binding!!

    private var currentPost: Post? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPost3Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        fetchPost()

        binding.btnGenerateJson.setOnClickListener {
            currentPost?.let {
                val jsonString = Gson().toJson(it)
                val intent = Intent(requireContext(), JsonDisplayActivity::class.java)
                intent.putExtra("json_data", jsonString)
                startActivity(intent)
            } ?: Toast.makeText(requireContext(), "Post not loaded yet!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun fetchPost() {
        RetrofitClient.api.getPost(userId = 1, id = 5).enqueue(object : Callback<List<Post>> {
            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>) {
                if (response.isSuccessful && !response.body().isNullOrEmpty()) {
                    currentPost = response.body()!![0]
                    binding.tvUserId.text = "User ID: ${currentPost!!.userId}"
                    binding.tvPostId.text = "Post ID: ${currentPost!!.id}"
                    binding.tvTitle.text = currentPost!!.title
                    binding.tvBody.text = currentPost!!.body
                }
            }

            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                Toast.makeText(requireContext(), "Failed: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
