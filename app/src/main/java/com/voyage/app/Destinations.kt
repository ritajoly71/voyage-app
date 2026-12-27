package com.voyage.app

object Destinations {

    private const val BASE = "https://www.diplomatie.gouv.fr/fr/conseils-aux-voyageurs/conseils-par-pays-destination/"

    val countries: List<Country> = listOf(
        // Europe
        Country("Italie", "Europe", listOf("Rome", "Venise", "Florence", "Naples"), BASE + "italie/"),
        Country("Espagne", "Europe", listOf("Barcelone", "Madrid", "Séville", "Valence"), BASE + "espagne/"),
        Country("Portugal", "Europe", listOf("Lisbonne", "Porto", "Faro"), BASE + "portugal/"),
        Country("Grèce", "Europe", listOf("Athènes", "Santorin", "Thessalonique"), BASE + "grece/"),

        // Asie
        Country("Japon", "Asie", listOf("Tokyo", "Kyoto", "Osaka"), BASE + "japon/"),
        Country("Thaïlande", "Asie", listOf("Bangkok", "Chiang Mai", "Phuket"), BASE + "thailande/"),
        Country("Vietnam", "Asie", listOf("Hanoï", "Hô Chi Minh-Ville", "Da Nang"), BASE + "vietnam/"),
        Country("Indonésie", "Asie", listOf("Bali", "Jakarta", "Yogyakarta"), BASE + "indonesie/"),

        // Amérique
        Country("États-Unis", "Amérique", listOf("New York", "Los Angeles", "Miami", "San Francisco"), BASE + "etats-unis/"),
        Country("Canada", "Amérique", listOf("Montréal", "Vancouver", "Toronto"), BASE + "canada/"),
        Country("Mexique", "Amérique", listOf("Mexico", "Cancún", "Oaxaca"), BASE + "mexique/"),
        Country("Pérou", "Amérique", listOf("Lima", "Cusco", "Arequipa"), BASE + "perou/"),

        // Afrique
        Country("Maroc", "Afrique", listOf("Marrakech", "Fès", "Essaouira"), BASE + "maroc/"),
        Country("Afrique du Sud", "Afrique", listOf("Le Cap", "Johannesburg", "Durban"), BASE + "afrique-du-sud/"),
        Country("Kenya", "Afrique", listOf("Nairobi", "Mombasa"), BASE + "kenya/"),

        // Océanie
        Country("Australie", "Océanie", listOf("Sydney", "Melbourne", "Brisbane"), BASE + "australie/"),
        Country("Nouvelle-Zélande", "Océanie", listOf("Auckland", "Wellington", "Queenstown"), BASE + "nouvelle-zelande/")
    )

    val continents: List<String> = countries.map { it.continent }.distinct()
}
