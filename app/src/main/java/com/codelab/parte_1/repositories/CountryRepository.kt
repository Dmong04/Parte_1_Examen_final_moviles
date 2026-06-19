package com.codelab.parte_1.repositories

import com.codelab.parte_1.models.Country

object CountryRepository {

    fun getCountries(): List<Country> {
        return listOf(
            Country("Costa Rica", "🇨🇷", "San José", "Español", "5.1 millones"),
            Country("México", "🇲🇽", "Ciudad de México", "Español", "126 millones"),
            Country("España", "🇪🇸", "Madrid", "Español", "47 millones"),
            Country("Estados Unidos", "🇺🇸", "Washington D.C.", "Inglés", "331 millones"),
            Country("Brasil", "🇧🇷", "Brasilia", "Portugués", "213 millones"),
            Country("Argentina", "🇦🇷", "Buenos Aires", "Español", "45 millones"),
            Country("Francia", "🇫🇷", "París", "Francés", "67 millones"),
            Country("Alemania", "🇩🇪", "Berlín", "Alemán", "83 millones"),
            Country("Italia", "🇮🇹", "Roma", "Italiano", "60 millones"),
            Country("Japón", "🇯🇵", "Tokio", "Japonés", "125 millones"),
            Country("Canadá", "🇨🇦", "Ottawa", "Inglés / Francés", "38 millones"),
            Country("Colombia", "🇨🇴", "Bogotá", "Español", "51 millones")
        )
    }
}