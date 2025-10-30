package com.android.biosafe

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ObjectAnimator
import android.graphics.drawable.Drawable
import android.media.Image
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.android.biosafe.DTO.Article
import com.android.biosafe.databinding.ActivityMainBinding
import com.bumptech.glide.Glide
import org.w3c.dom.Text
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity(), ActionBarController, SlidingPanelController, ArticlePanelController, NewsPanelController {


    private lateinit var binding: ActivityMainBinding
    private lateinit var actionBarLayout: View
    private var categoryPanel: View? = null
    private var articlePanel: View? = null
    private var newsPanel: View? = null
    private var isPanelInitialized = false
    private var isArticlePanelInitialized = false
    private var isNewsPanelInitialized = false



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        categoryPanel = binding.panelCategory
        isPanelInitialized = true
        articlePanel = binding.panelArticle
        isArticlePanelInitialized = true
        newsPanel = binding.panelNews
        isNewsPanelInitialized = true

        createActionBar()

        val navView: BottomNavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        navView.setupWithNavController(navController)

        setActionBarTitle("Главная")
        showActionBar(true)
        showBackButton(false)
        showSearchButton(false)
        showMoreButton(false)
    }


    fun createActionBar() {
        actionBarLayout = layoutInflater.inflate(R.layout.view_action_bar, binding.toolbar, false)
        binding.toolbar.removeAllViews()
        binding.toolbar.addView(actionBarLayout, ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT)
        )
    }

    override fun showActionBar(show: Boolean) {
        binding.appBarLayout.visibility = if (show) View.VISIBLE else View.GONE
    }

    override fun showBackButton(show: Boolean) {
        val backBtn = actionBarLayout.findViewById<ImageButton>(R.id.btn_GoBack)
        backBtn.visibility = if (show) View.VISIBLE else View.GONE
        if (show) backBtn.setOnClickListener { onBackPressed() }
    }

    override fun showSearchButton(show: Boolean) {
        val searchBtn = actionBarLayout.findViewById<ImageButton>(R.id.btn_Search)
        searchBtn.visibility = if (show) View.VISIBLE else View.GONE

        if (show) {
            searchBtn.setOnClickListener {
                Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun showMoreButton(show: Boolean) {
        val moreBtn = actionBarLayout.findViewById<ImageButton>(R.id.btn_ExtraMenu)
        moreBtn.visibility = if (show) View.VISIBLE else View.GONE

        if (show) {
            moreBtn.setOnClickListener {
                Toast.makeText(this, "More clicked", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun setActionBarTitle(text: String) {
        val titleView = actionBarLayout.findViewById<TextView>(R.id.action_bar_app_title)
        titleView.text = text
    }


    var isCategoryPanelOpened = false
    override fun openPanel() {
        if (isCategoryPanelOpened || !isPanelInitialized) return
        isCategoryPanelOpened = true

        categoryPanel?.visibility = View.VISIBLE
        categoryPanel?.alpha = 0f

        val animator = ObjectAnimator.ofFloat(categoryPanel, "alpha", 0f, 1f)
        animator.duration = 200
        animator.start()

        val btnGoBack = categoryPanel?.findViewById<ImageButton>(R.id.btn_GoBack)
        btnGoBack?.setOnClickListener { closePanel() }
    }

    override fun closePanel() {
        if (!isCategoryPanelOpened || !isPanelInitialized) return
        isCategoryPanelOpened = false

        val animator = ObjectAnimator.ofFloat(categoryPanel, "alpha", 1f, 0f)
        animator.duration = 200
        animator.start()

        animator.addListener(object: AnimatorListenerAdapter(){
            override fun onAnimationEnd(animation: Animator){
                categoryPanel?.visibility = View.GONE
            }
        })

    }

    override fun populatePanel(content: List<Article>) {
        if (!isPanelInitialized) return

        val containerArticles = categoryPanel?.findViewById<LinearLayout>(R.id.container_articles)
        containerArticles?.removeAllViews()

        content.forEach { item ->
            val itemView = createArticleView(item)
            containerArticles?.addView(itemView)
        }
    }

    fun createArticleView(data: Article): View{

        val btnArticle = Button(this).apply {
            text = data.name

            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 200
            )

            setOnClickListener {
                openArticle()
                fillArticle(data.category.name, data.name, data.text)
            }
        }

        return btnArticle
    }

    override fun setPanelTitle(title: String) {
        if (!isPanelInitialized) return
        categoryPanel?.findViewById<TextView>(R.id.category_name)?.text = title
    }




    var isArticlePanelOpened = false
    override fun openArticle() {
        if (isArticlePanelOpened || !isArticlePanelInitialized) return


        articlePanel?.visibility = View.VISIBLE
        articlePanel?.alpha = 0f

        val animator = ObjectAnimator.ofFloat(articlePanel, "alpha", 0f, 1f)
        animator.duration = 200
        animator.start()

        isArticlePanelOpened = true
        val btnGoBack = articlePanel?.findViewById<ImageButton>(R.id.btn_GoBack)
        btnGoBack?.setOnClickListener { closeArticle() }
    }

    override fun closeArticle() {
        if (!isArticlePanelOpened || !isPanelInitialized) return


        val animator = ObjectAnimator.ofFloat(articlePanel, "alpha", 1f, 0f)
        animator.duration = 200
        animator.start()
        animator.addListener(object: AnimatorListenerAdapter(){
            override fun onAnimationEnd(animation: Animator) {
                super.onAnimationEnd(animation)
                articlePanel?.visibility = View.GONE
            }
        })
        isArticlePanelOpened = false
    }

    override fun fillArticle(hatTitle: String, name: String, content: String) {
        val categoryTitle = articlePanel?.findViewById<TextView>(R.id.category_name)
        val title = articlePanel?.findViewById<TextView>(R.id.article_name)
        val text = articlePanel?.findViewById<TextView>(R.id.article_details)

        categoryTitle?.text = hatTitle
        title?.text = name
        text?.text = content
    }



    var isNewsPanelOpened = false
    override fun openNewsPanel() {
        if (!isNewsPanelInitialized || isNewsPanelOpened) return

        newsPanel?.visibility = View.VISIBLE
        newsPanel?.alpha = 0f

        val animator = ObjectAnimator.ofFloat(newsPanel, "alpha", 0f, 1f)
        animator.duration = 200
        animator.start()

        isNewsPanelOpened = true
        val btnGoBack = newsPanel?.findViewById<ImageButton>(R.id.btn_GoBack)
        btnGoBack?.setOnClickListener { closeNewsPanel() }

    }
    override fun closeNewsPanel() {
        if (!isNewsPanelInitialized || !isNewsPanelOpened) return

        val animator = ObjectAnimator.ofFloat(newsPanel, "alpha", 1f, 0f)
        animator.duration = 200
        animator.start()
        animator.addListener(object: AnimatorListenerAdapter(){
            override fun onAnimationEnd(animation: Animator) {
                super.onAnimationEnd(animation)
                newsPanel?.visibility = View.GONE
            }
        })
        isNewsPanelOpened = false
    }

    override fun fillNewsPanel(header: String, text: String, header_image: String) {
        val title = newsPanel?.findViewById<TextView>(R.id.news_title)
        val details = newsPanel?.findViewById<TextView>(R.id.news_details)
        val image = newsPanel?.findViewById<ImageView>(R.id.img_news_hat)

        title?.text = header
        details?.text = text

        Glide.with(this)
            .load(header_image)
            .error(R.drawable.ic_not_found)
            .into(image!!)
    }
}
