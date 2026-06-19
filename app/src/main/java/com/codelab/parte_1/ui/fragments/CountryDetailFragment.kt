package com.codelab.parte_1.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.codelab.parte_1.R
import com.codelab.parte_1.models.Country
import com.google.android.material.button.MaterialButton

class CountryDetailFragment : Fragment() {

    private lateinit var tvDetailFlag: TextView
    private lateinit var tvDetailName: TextView
    private lateinit var tvDetailCapital: TextView
    private lateinit var tvDetailLanguage: TextView
    private lateinit var tvDetailPopulation: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragment_country_detail,
            container,
            false
        )
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        tvDetailFlag = view.findViewById(R.id.tvDetailFlag)
        tvDetailName = view.findViewById(R.id.tvDetailName)
        tvDetailCapital = view.findViewById(R.id.tvDetailCapital)
        tvDetailLanguage = view.findViewById(R.id.tvDetailLanguage)
        tvDetailPopulation = view.findViewById(R.id.tvDetailPopulation)

        val btnBack: MaterialButton =
            view.findViewById(R.id.btnBack)

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val country = arguments?.getSerializable(ARG_COUNTRY) as? Country

        country?.let {
            bindCountry(it)
        }
    }

    private fun bindCountry(country: Country) {
        tvDetailFlag.text = country.flagEmoji
        tvDetailName.text = country.name
        tvDetailCapital.text = country.capital
        tvDetailLanguage.text = country.language
        tvDetailPopulation.text = country.population
    }

    companion object {
        const val TAG = "CountryDetailFragment"
        private const val ARG_COUNTRY = "arg_country"

        fun newInstance(country: Country): CountryDetailFragment {
            return CountryDetailFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(ARG_COUNTRY, country)
                }
            }
        }
    }
}