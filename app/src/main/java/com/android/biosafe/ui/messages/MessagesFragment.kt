package com.android.biosafe.ui.messages

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.android.biosafe.ActionBarController
import com.android.biosafe.DTO.Message
import com.android.biosafe.MainViewModel
import com.android.biosafe.R
import com.android.biosafe.databinding.FragmentMessagesBinding
import kotlin.getValue

class MessagesFragment : Fragment() {

    private var _binding: FragmentMessagesBinding? = null
    private val binding get() = _binding!!

    val mainViewModel: MainViewModel by activityViewModels()
    private lateinit var actionBarController: ActionBarController



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?): View {


        _binding = FragmentMessagesBinding.inflate(inflater, container, false)
        val root: View = binding.root
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        setupMessageObserver()
        loadData()
    }

    override fun onResume() {
        super.onResume()
        actionBarController = context as ActionBarController
        actionBarController.showActionBar(true)
        actionBarController.setActionBarTitle("Сообщения")
        actionBarController.showBackButton(true)
        actionBarController.showSearchButton(true)
        actionBarController.showMoreButton(true)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }






    private fun loadData(){
        mainViewModel.loadMessages()
    }

    fun setupMessageObserver(){
        mainViewModel.messages.observe(viewLifecycleOwner) {messages ->
            setupMessages(messages)
        }
    }

    fun setupMessages(messages: List<Message>){
        val container = binding.containerMessages
        container.removeAllViews()

        if (messages.isNotEmpty()){
            messages.reversed().forEach { message ->
                val messageView = createMessageView(message)
                container.addView(messageView)
            }
        }
    }

    fun createMessageView(message: Message): View{
        val inflater = LayoutInflater.from(requireContext())
        val messageView = inflater.inflate(R.layout.view_message_item, binding.containerMessages, false)

        val region = messageView.findViewById<TextView>(R.id.region_message)
        val title = messageView.findViewById<TextView>(R.id.title_message)
        val date = messageView.findViewById<TextView>(R.id.date_message)

        region.text = message.regionText
        title.text = message.text
        date.text = message.createDate

        val layoutParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT).apply {
                setMargins(0,0,0,34)
        }
        messageView.layoutParams = layoutParams

        return messageView
    }

}