package com.android.biosafe

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.android.biosafe.DTO.Article
import com.android.biosafe.DTO.ArticleCategories
import com.android.biosafe.DTO.Message
import com.android.biosafe.DTO.New
import com.android.biosafe.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex


class MainViewModel(application: Application): AndroidViewModel(application)
{
    val apiService = RetrofitClient.apiService


    private val _messages = MutableLiveData<List<Message>>()
    val messages: LiveData<List<Message>> = _messages


    private val _categories = MutableLiveData<List<ArticleCategories>>()
    val categories: LiveData<List<ArticleCategories>> = _categories


    private val _news = MutableLiveData<List<New>>()
    val news: LiveData<List<New>> = _news

    private val _articles = MutableLiveData<List<Article>>()
    val articles: LiveData<List<Article>> = _articles


    fun loadMessages()
    {
        viewModelScope.launch {
            try {
                val messagesResponse = apiService.getAllMessages()
                _messages.value = messagesResponse
            }
            catch (e: Exception) {
                println("----HTTP ERROR MESSAGES----> ${e.message}")
                e.printStackTrace()
            }
        }
    }
    fun loadCategories(){
        viewModelScope.launch {
            try {
                val categoriesResponse = apiService.getArticleCategories()
                _categories.value = categoriesResponse
            }
            catch (e: Exception) {
                println("----HTTP ERROR CATEGORIES----> ${e.message}")
                e.printStackTrace()
            }
        }
    }
    fun loadNews(){
        viewModelScope.launch {
            try {
                val newsResponse = apiService.getNews()
                _news.value = newsResponse
            }
            catch (e: Exception) {
                println("----HTTP ERROR NEWS----> ${e.message}")
                e.printStackTrace()
            }
        }
    }
    fun getArticles(categoryID: Int){
        viewModelScope.launch {
            try {
                val articlesResponse = apiService.getArticles(categoryID)
                println("----HTTPGET---->$articlesResponse")
                _articles.value = articlesResponse
            } catch (e: Exception) {
                println("----HTTP ERROR----> ${e.message}")
            }
        }
    }
}