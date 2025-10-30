package com.android.biosafe.ui.home

import android.media.Image
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.android.biosafe.ActionBarController
import com.android.biosafe.DTO.ArticleCategories
import com.android.biosafe.DTO.Message
import com.android.biosafe.DTO.New
import com.android.biosafe.MainViewModel
import com.android.biosafe.NewsPanelController
import com.android.biosafe.R
import com.android.biosafe.SlidingPanelController
import com.android.biosafe.databinding.FragmentHomeBinding
import com.bumptech.glide.Glide

class HomeFragment : Fragment()
{

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    val mainViewModel: MainViewModel by activityViewModels()
    private lateinit var actionBarController: ActionBarController
    private lateinit var slidingPanelCategory: SlidingPanelController
    private lateinit var newsPanelController: NewsPanelController






    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?) : View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        return root
    }


    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupMessageObserver()
        setupCategoriesObserver()
        setupNewsObserver()
        loadData()
    }


    override fun onResume() {
        super.onResume()
        actionBarController = context as ActionBarController
        slidingPanelCategory = context as SlidingPanelController
        newsPanelController = context as NewsPanelController
        actionBarController.showActionBar(true)
        actionBarController.setActionBarTitle("Главная")
        actionBarController.showBackButton(false)
        actionBarController.showSearchButton(false)
        actionBarController.showMoreButton(false)
    }

    override fun onDestroyView() {

        super.onDestroyView()
        _binding = null
    }






    private fun setupMessageObserver(){

        mainViewModel.messages.observe(viewLifecycleOwner) { messages ->
            setupMessages(messages)
        }
    }

    private fun setupCategoriesObserver(){

        mainViewModel.categories.observe(viewLifecycleOwner) { categories ->
            setupCategories(categories)
        }
    }

    private fun setupNewsObserver(){
        mainViewModel.news.observe(viewLifecycleOwner) {news ->
            setupNews(news)
            hideLoading()
        }
    }

    private fun setupArticlesObserver(){
        mainViewModel.articles.observe(viewLifecycleOwner) { articles ->
            slidingPanelCategory.populatePanel(articles)
        }
    }

    private fun loadData(){
        showLoading()
        mainViewModel.loadMessages()
        mainViewModel.loadCategories()
        mainViewModel.loadNews()
    }





    fun setupMessages(messages: List<Message>) {
        val home_container = binding.containerHomeMessages
        home_container.removeAllViews()

        if (messages.isNotEmpty())
        {
            for (message in messages.reversed()){
                val messageView = createMessageView(message)
                home_container.addView(messageView)
            }
        }
    }
    private fun createMessageView(message: Message): View {
        val inflater = LayoutInflater.from(requireContext())
        val messageView = inflater.inflate(R.layout.view_message_item, binding.containerHomeMessages, false)

        val region = messageView.findViewById<TextView>(R.id.region_message)
        val title = messageView.findViewById<TextView>(R.id.title_message)
        val date = messageView.findViewById<TextView>(R.id.date_message)

        region.text = message.regionText
        title.text = message.text
        date.text = message.createDate

        val layoutParams = LinearLayout.LayoutParams(
            900, 500).apply {
            setMargins(0,12,24,12)
        }
        messageView.layoutParams = layoutParams

        val background = ContextCompat.getDrawable(requireContext(), R.drawable.bg_message_rounded)
        messageView.background = background

        return messageView
    }


    fun setupCategories(categories: List<ArticleCategories>){
        val container = binding.containerHomeArticles
        container.removeAllViews()

        println("SETTING CATEGORIES")
        if (!categories.isEmpty()){
            categories.forEach { category ->
                val categoryView = createCategoryView(category)
                container.addView(categoryView)
            }
        }
    }
    private fun createCategoryView(category: ArticleCategories): View {
        val inflater = LayoutInflater.from(requireContext())
        val categoryView = inflater.inflate(R.layout.view_article_category_item, binding.containerHomeArticles, false)

        val title = categoryView.findViewById<TextView>(R.id.category_name)
        val image = categoryView.findViewById<ImageView>(R.id.category_image)

        title.text = category.name

        println("LOAD: category button:\nTitle=${category.name}\nImage=${category.imageUrl}")
        Glide.with(categoryView.context)
            .load(category.imageUrl)
            .placeholder(R.drawable.bg_message_rounded)
            .error(R.drawable.ic_not_found)
            .into(image)

        val layoutParams = LinearLayout.LayoutParams(
            666,666).apply {
                setMargins(0,12,24,12)
        }
        categoryView.layoutParams = layoutParams


        categoryView.setOnClickListener {
            setupArticlesObserver()
            mainViewModel.getArticles(category.categoryID)
            slidingPanelCategory.setPanelTitle("${title.text}")
            slidingPanelCategory.openPanel()
        }
        return categoryView
    }


    fun setupNews(news: List<New>){
        val container = binding.containerHomeNews
        container.removeAllViews()

        news.reversed().forEach { new ->
            val newsView = createNewsView(new)
            container.addView(newsView)
        }
    }
    private fun HomeFragment.createNewsView(new: New): View {
        val inflater = LayoutInflater.from(requireContext())
        val newsView = inflater.inflate(R.layout.view_news_item, binding.containerHomeNews, false)

        val title = newsView.findViewById<TextView>(R.id.news_title)
        val image = newsView.findViewById<ImageView>(R.id.news_image)

        title.text = new.title

        Glide.with(newsView.context)
            .load(new.newsImageUrl)
            .placeholder(R.drawable.bg_message_rounded)
            .error(R.drawable.ic_not_found)
            .into(image)

        val layoutParams = LinearLayout.LayoutParams(
            950, 550
        ).apply {
            setMargins(0, 12,24,12)
        }
        newsView.layoutParams = layoutParams

        newsView.setOnClickListener {
            newsPanelController.openNewsPanel()
            newsPanelController.fillNewsPanel(new.title, new.content, new.newsImageUrl)
        }
        return newsView
    }



//    private fun setupSearchBar(){
//        binding.searchHome.addTextChangedListener(: TextWatcher{
//            override fun afterTextChanged(s: Editable?) {
//                //TODO: реализовать фильтрацию всех элементов по поиску
//                Toast.makeText(requireContext(), "Изменение", Toast.LENGTH_SHORT).show()
//            }
//        })
//    }







    fun showLoading() {
        binding.shimmerLayoutMessages.startShimmer()
        binding.shimmerLayoutMessages.visibility = View.VISIBLE
        binding.shimmerLayoutArticles.startShimmer()
        binding.shimmerLayoutArticles.visibility = View.VISIBLE
        binding.shimmerLayoutNews.startShimmer()
        binding.shimmerLayoutNews.visibility = View.VISIBLE
    }

    fun hideLoading() {
        binding.shimmerLayoutMessages.stopShimmer()
        binding.shimmerLayoutMessages.visibility = View.GONE
        binding.shimmerLayoutArticles.stopShimmer()
        binding.shimmerLayoutArticles.visibility = View.GONE
        binding.shimmerLayoutNews.stopShimmer()
        binding.shimmerLayoutNews.visibility = View.GONE
    }


}
