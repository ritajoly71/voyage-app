package com.voyage.app.data

/** Pour ajouter un pays : vérifier sa fiche France Diplomatie puis ajouter un bloc. */
object Catalogue {
    private fun country(name: String, continent: String, slug: String, safety: String, cities: String) =
        Country(name, continent, slug, safety, cities.split(",").map { it.trim() })

    val countries = listOf(
        country("Espagne", "Europe", "espagne", "Vigilance normale sur l’ensemble du pays.",
            "Madrid, Barcelone, Valence, Séville, Saragosse, Malaga, Murcie, Palma, Las Palmas, Bilbao, Alicante, Cordoue, Valladolid, Vigo, Gijón"),
        country("Japon", "Asie", "japon", "Pays globalement sûr. Zones interdites ou restreintes autour de la centrale de Fukushima-1. Risques de séismes et de typhons.",
            "Tokyo, Yokohama, Osaka, Nagoya, Sapporo, Fukuoka, Kobe, Kyoto, Kawasaki, Saitama, Hiroshima, Kitakyushu, Chiba, Niigata, Hamamatsu"),
        country("Maurice", "Afrique", "maurice", "Vigilance normale sur l’ensemble du pays (zones du 11/03/2026). Éviter les lieux isolés.",
            "Port-Louis, Beau-Bassin Rose-Hill, Vacoas-Phoenix, Curepipe, Quatre Bornes, Triolet, Goodlands, Centre de Flacq, Mahébourg, Saint-Pierre, Grand Baie, Flic-en-Flac, Rose-Belle, Chemin-Grenier, Surinam"),
        country("Canada", "Amérique du Nord", "canada", "Vigilance normale sur l’ensemble du territoire (zones du 05/03/2026).",
            "Toronto, Montréal, Vancouver, Calgary, Edmonton, Ottawa, Winnipeg, Québec, Hamilton, Kitchener, London, Halifax, Victoria, Windsor, Saskatoon"),
        country("Uruguay", "Amérique du Sud", "uruguay", "Vigilance normale hors Montevideo et Canelones (en vigilance renforcée, donc exclus de la roulette).",
            "Salto, Paysandú, Maldonado, Rivera, Tacuarembó, Melo, Mercedes, Artigas, Minas, San José de Mayo, Durazno, Florida, Treinta y Tres, Rocha, Fray Bentos"),
        country("Australie", "Océanie", "australie", "Vigilance normale sur l’ensemble du territoire (zones du 04/03/2026). Incendies, inondations, cyclones.",
            "Sydney, Melbourne, Brisbane, Perth, Adélaïde, Gold Coast, Canberra, Newcastle, Wollongong, Hobart, Geelong, Townsville, Cairns, Darwin, Toowoomba"),
        country("Portugal", "Europe", "portugal", "Vigilance normale sur l’ensemble du pays.",
            "Lisbonne, Porto, Vila Nova de Gaia, Amadora, Braga, Coimbra, Funchal, Setúbal, Almada, Aveiro, Évora, Faro, Guimarães, Leiria, Viseu"),
        country("Suède", "Europe", "suede", "Vigilance normale sur l’ensemble du pays.",
            "Stockholm, Göteborg, Malmö, Uppsala, Västerås, Örebro, Linköping, Helsingborg, Jönköping, Norrköping, Lund, Umeå, Gävle, Borås, Södertälje"),
        country("Finlande", "Europe", "finlande", "Vigilance normale sur l’ensemble du pays. Consulte les alertes récentes (incident de missile signalé par la presse en décembre 2026).",
            "Helsinki, Espoo, Tampere, Vantaa, Oulu, Turku, Jyväskylä, Lahti, Kuopio, Pori, Joensuu, Lappeenranta, Vaasa, Hämeenlinna, Rovaniemi"),
        country("Belgique", "Europe", "belgique", "Vigilance normale sur l’ensemble du pays.",
            "Bruxelles, Anvers, Gand, Charleroi, Liège, Bruges, Namur, Louvain, Mons, Alost, Malines, La Louvière, Courtrai, Hasselt, Ostende"),
        country("Slovénie", "Europe", "slovenie", "Vigilance normale sur l’ensemble du pays.",
            "Ljubljana, Maribor, Celje, Kranj, Koper, Velenje, Novo Mesto, Ptuj, Trbovlje, Kamnik, Jesenice, Nova Gorica, Domžale, Škofja Loka, Murska Sobota"),
        country("Roumanie", "Europe", "roumanie", "Vigilance normale sur l’ensemble du pays.",
            "Bucarest, Cluj-Napoca, Iași, Constanța, Timișoara, Brașov, Craiova, Galați, Oradea, Ploiești, Brăila, Arad, Pitești, Sibiu, Bacău"),
        country("Serbie", "Europe", "serbie", "Vigilance normale sur l’ensemble du pays.",
            "Belgrade, Novi Sad, Niš, Kragujevac, Subotica, Zrenjanin, Pančevo, Čačak, Kruševac, Kraljevo, Novi Pazar, Smederevo, Leskovac, Valjevo, Užice"),
        country("Tchéquie", "Europe", "republique-tcheque", "Vigilance normale sur l’ensemble du pays.",
            "Prague, Brno, Ostrava, Plzeň, Liberec, Olomouc, České Budějovice, Hradec Králové, Ústí nad Labem, Pardubice, Zlín, Havířov, Kladno, Most, Karlovy Vary"),
        country("Danemark", "Europe", "danemark", "Vigilance normale sur l’ensemble du pays.",
            "Copenhague, Aarhus, Odense, Aalborg, Esbjerg, Randers, Kolding, Horsens, Vejle, Roskilde, Herning, Helsingør, Silkeborg, Næstved, Viborg"),
        country("Pays-Bas", "Europe", "pays-bas", "Vigilance normale sur l’ensemble du pays.",
            "Amsterdam, Rotterdam, La Haye, Utrecht, Eindhoven, Groningue, Tilbourg, Almere, Bréda, Nimègue, Apeldoorn, Haarlem, Arnhem, Enschede, Maastricht"),
        country("Lituanie", "Europe", "lituanie", "Vigilance normale sur l’ensemble du pays. Reste loin de la frontière russe (Kaliningrad).",
            "Vilnius, Kaunas, Klaipėda, Šiauliai, Panevėžys, Alytus, Marijampolė, Mažeikiai, Jonava, Utena, Kėdainiai, Telšiai, Tauragė, Ukmergė, Palanga"),
        country("Lettonie", "Europe", "lettonie", "Vigilance normale sur l’ensemble du pays. Alertes aux drones possibles.",
            "Riga, Daugavpils, Liepāja, Jelgava, Jūrmala, Ventspils, Rēzekne, Valmiera, Ogre, Jēkabpils, Salaspils, Cēsis, Tukums, Sigulda, Kuldīga"),

        // Pays ajoutés ensuite : fiche France Diplomatie pas encore vérifiée.
        // Remplacer le texte de sécurité de chaque pays après vérification de sa fiche.
        country("États-Unis", "Amérique du Nord", "etats-unis", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "New York, Los Angeles, Chicago, Houston, Phoenix, Philadelphie, San Antonio, San Diego, Dallas, San Francisco, Seattle, Boston, Miami, Denver, La Nouvelle-Orléans"),
        country("Italie", "Europe", "italie", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Rome, Milan, Naples, Turin, Palerme, Gênes, Bologne, Florence, Bari, Catane, Venise, Vérone, Trieste, Padoue, Parme"),
        country("Allemagne", "Europe", "allemagne", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Berlin, Hambourg, Munich, Cologne, Francfort, Stuttgart, Düsseldorf, Leipzig, Dortmund, Essen, Brême, Dresde, Hanovre, Nuremberg, Heidelberg"),
        country("Royaume-Uni", "Europe", "royaume-uni", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Londres, Birmingham, Manchester, Glasgow, Liverpool, Leeds, Édimbourg, Bristol, Cardiff, Belfast, Newcastle, Sheffield, Nottingham, Oxford, Cambridge"),
        country("Irlande", "Europe", "irlande", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Dublin, Cork, Limerick, Galway, Waterford, Drogheda, Dundalk, Kilkenny, Sligo, Killarney, Tralee, Ennis, Wexford, Athlone, Letterkenny"),
        country("Grèce", "Europe", "grece", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Athènes, Thessalonique, Patras, Héraklion, Larissa, Volos, Ioannina, La Canée, Rhodes, Corfou, Kalamata, Kavala, Chalcis, Nauplie, Réthymnon"),
        country("Suisse", "Europe", "suisse", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Zurich, Genève, Bâle, Lausanne, Berne, Winterthour, Lucerne, Saint-Gall, Lugano, Bienne, Thoune, Fribourg, Neuchâtel, Sion, Montreux"),
        country("Autriche", "Europe", "autriche", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Vienne, Graz, Linz, Salzbourg, Innsbruck, Klagenfurt, Villach, Wels, Sankt Pölten, Dornbirn, Wiener Neustadt, Steyr, Feldkirch, Bregenz, Leoben"),
        country("Norvège", "Europe", "norvege", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Oslo, Bergen, Trondheim, Stavanger, Kristiansand, Drammen, Fredrikstad, Tromsø, Sandnes, Ålesund, Bodø, Tønsberg, Haugesund, Molde, Lillehammer"),
        country("Corée du Sud", "Asie", "coree-du-sud", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Séoul, Busan, Incheon, Daegu, Daejeon, Gwangju, Suwon, Ulsan, Changwon, Jeonju, Cheongju, Jeju, Gyeongju, Pohang, Chuncheon"),
        country("Nouvelle-Zélande", "Océanie", "nouvelle-zelande", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Auckland, Wellington, Christchurch, Hamilton, Tauranga, Dunedin, Napier, Palmerston North, Nelson, Rotorua, New Plymouth, Whangarei, Invercargill, Queenstown, Gisborne"),
        country("Argentine", "Amérique du Sud", "argentine", "Fiche non vérifiée dans l’appli : consulte France Diplomatie avant de réserver.",
            "Buenos Aires, Córdoba, Mendoza, La Plata, San Miguel de Tucumán, Mar del Plata, Salta, Santa Fe, San Juan, Neuquén, Bahía Blanca, Corrientes, Posadas, San Carlos de Bariloche, Ushuaia")
    )

    val continents: List<String> get() = countries.map { it.continent }.distinct()

    fun find(name: String) = countries.firstOrNull { it.name == name }

    /** Tirage continent, puis pays, puis ville. Les futurs filtres et exclusions se brancheront ici. */
    fun draw(continent: String?): Draw {
        val chosen = continent ?: continents.random()
        val country = countries.filter { it.continent == chosen }.random()
        return Draw(country, country.cities.random())
    }
}
