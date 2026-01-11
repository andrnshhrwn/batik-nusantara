package com.pab.batik_nusantara.ui.dashboard

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout
import com.pab.batik_nusantara.DetailBatik
import com.pab.batik_nusantara.R
import com.pab.batik_nusantara.auth.SessionManager
import com.pab.batik_nusantara.viewModel.DashboardViewModel
import com.pab.batik_nusantara.ui.adapter.BatikAdapter

class DashboardFragment : Fragment() {

    private lateinit var adapter: BatikAdapter
    private lateinit var viewModel: DashboardViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupHeader(view)

        adapter = BatikAdapter { batik ->
            val intent = Intent(requireContext(), DetailBatik::class.java)
            intent.putExtra("EXTRA_BATIK", batik)
            startActivity(intent)
        }

        val rv = view.findViewById<RecyclerView>(R.id.rvDashboard)
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = adapter

        viewModel = ViewModelProvider(this)[DashboardViewModel::class.java]
        viewModel.batikData.observe(viewLifecycleOwner) { data ->
            adapter.setData(data)
        }

        setupTabs(view.findViewById(R.id.tabFilters))
        viewModel.fetchData()
    }

    private fun setupTabs(tabLayout: TabLayout) {
        val categories = listOf("All", "Solo", "Cirebon", "Pekalongan", "Yogyakarta", "Magetan", "Banten", "Madura")
        tabLayout.removeAllTabs()
        categories.forEach { tabLayout.addTab(tabLayout.newTab().setText(it)) }

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                val selectedCategory = tab?.text.toString()
                viewModel.fetchData(selectedCategory)
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun setupHeader(view: View) {
        val sessionManager = SessionManager(requireContext())
        val tvUsername = view.findViewById<TextView>(R.id.tvFullname)
        tvUsername.text = sessionManager.getUserName() ?: "User"
    }

    override fun onResume() {
        super.onResume()
        val sessionManager = SessionManager(requireContext())
        val tvUsername = view?.findViewById<TextView>(R.id.tvFullname)
        tvUsername?.text = sessionManager.getUserName() ?: "User"
    }

    companion object {
        @JvmStatic
        fun newInstance() = DashboardFragment()
    }
}