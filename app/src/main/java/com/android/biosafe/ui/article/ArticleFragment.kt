package com.android.biosafe.ui.article

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.constraintlayout.helper.widget.Grid
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.ViewModelProvider
import com.android.biosafe.ActionBarController
import com.android.biosafe.DTO.ArticleCategories
import com.android.biosafe.MainViewModel
import com.android.biosafe.R
import com.android.biosafe.SlidingPanelController
import com.android.biosafe.databinding.FragmentArticleBinding
import com.bumptech.glide.Glide
import kotlin.collections.forEach
import kotlin.getValue

class ArticleFragment : Fragment() {

    private var _binding: FragmentArticleBinding? = null
    private val binding get() = _binding!!

    val mainViewModel: MainViewModel by activityViewModels()
    private lateinit var actionBarController: ActionBarController
    private lateinit var slidingPanelController: SlidingPanelController

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?): View {


        _binding = FragmentArticleBinding.inflate(inflater, container, false)
        val root: View = binding.root

        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



        setupCategoriesObserver()
        loadData()

    }

    override fun onResume() {
        super.onResume()
        actionBarController = context as ActionBarController
        slidingPanelController = context as SlidingPanelController
        actionBarController.showActionBar(true)
        actionBarController.setActionBarTitle("Памятки")
        actionBarController.showBackButton(true)
        actionBarController.showSearchButton(false)
        actionBarController.showMoreButton(false)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }





    private fun setupCategoriesObserver(){

        mainViewModel.categories.observe(viewLifecycleOwner) { categories ->
            setupCategories(categories)
        }
    }

    private fun loadData(){
        mainViewModel.loadCategories()
    }


    fun setupCategories(categories: List<ArticleCategories>){
        val container = binding.containerArticle
        container.removeAllViews()

        if (!categories.isEmpty()){
            categories.forEach { category ->
                val categoryView = createCategoryView(category)
                container.addView(categoryView)
            }
        }
    }
    private fun createCategoryView(category: ArticleCategories): View {
        val inflater = LayoutInflater.from(requireContext())
        val categoryView = inflater.inflate(R.layout.view_article_category_item, binding.containerArticle, false)

        val title = categoryView.findViewById<TextView>(R.id.category_name)
        val image = categoryView.findViewById<ImageView>(R.id.category_image)

        title.text = category.name

        Glide.with(categoryView.context)
            .load(category.imageUrl)
            .placeholder(R.drawable.bg_message_rounded)
            .error(R.drawable.ic_not_found)
            .into(image)
        val layoutParams = LinearLayout.LayoutParams(
            476, 476).apply {
            setMargins(0,12,24,12)
        }
        categoryView.layoutParams = layoutParams

        categoryView.setOnClickListener {
            setupArticleObserver()
            mainViewModel.getArticles(category.categoryID)
            slidingPanelController.openPanel()
            slidingPanelController.setPanelTitle("${title.text}")
        }
        return categoryView
    }

    private fun setupArticleObserver(){
        mainViewModel.articles.observe(viewLifecycleOwner){ articles ->
            slidingPanelController.populatePanel(articles)
        }
    }
}