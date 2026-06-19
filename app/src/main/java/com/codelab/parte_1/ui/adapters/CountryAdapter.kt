package com.codelab.parte_1.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.codelab.parte_1.R
import com.codelab.parte_1.models.Country


class CountryAdapter(
    private val countryList: List<Country>,
    private val onCountryClick: (Country) -> Unit
) : RecyclerView.Adapter<CountryAdapter.CountryViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CountryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_country, parent, false)

        return CountryViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CountryViewHolder,
        position: Int
    ) {
        val country = countryList[position]

        holder.tvFlag.text = country.flagEmoji
        holder.tvCountryName.text = country.name

        holder.itemView.setOnClickListener {
            onCountryClick(country)
        }
    }

    override fun getItemCount(): Int = countryList.size

    class CountryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvFlag: TextView = itemView.findViewById(R.id.tvFlag)
        val tvCountryName: TextView = itemView.findViewById(R.id.tvCountryName)

    }
}