package com.codelab.parte_1.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codelab.parte_1.R
import com.codelab.parte_1.models.Country
import com.codelab.parte_1.repositories.CountryRepository
import com.codelab.parte_1.ui.adapters.CountryAdapter

class CountryListFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragment_country_list,
            container,
            false
        )
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recyclerViewCountries)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        recyclerView.adapter = CountryAdapter(
            CountryRepository.getCountries(),
            ::openCountryDetail
        )
    }

    private fun openCountryDetail(country: Country) {
        val detailFragment = CountryDetailFragment.newInstance(country)

        parentFragmentManager
            .beginTransaction()
            .replace(
                R.id.fragmentContainer,
                detailFragment,
                CountryDetailFragment.TAG
            )
            .addToBackStack(null)
            .commit()
    }

    companion object {
        const val TAG = "CountryListFragment"
    }
}