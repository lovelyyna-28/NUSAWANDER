package id.nusawander.app.data.local

import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.model.DestinationCategory

/** URL gambar diambil dari export Google Stitch. Bisa diganti aset lokal drawable. */
object NusaImages {
    const val HERO_PADAR = "https://lh3.googleusercontent.com/aida-public/AB6AXuBRdkXS1Bd2lo6xpBIsksHmaaDDDr42CpCB7vLyGtdeT5ZyiUX1KD1Fxqfa8PFk7ickFHri-WOxQKZ6BW7d6WPFE9GA3sI1-YopFyIvdlF4ShdOvMj0beX6zsn2ajctOmDnexF6UkK4Z7Y4HxumvTet-ME7O59bdwiJ--MudvsUZJqIp4d1E3yfyodMjHaGRNt_YvqDk1EvIpDAVfrVjM12W5fjZNuTmzc6-Va6aA"
    const val BOROBUDUR = "https://lh3.googleusercontent.com/aida-public/AB6AXuCVI6KArDUtCqUGPtxvAFOrzhbUdq_McVR_rjvs4kCH-Ny5uD5GCsieOU60HbNBdV08J9dPsgpQQG4YvmSgh8eZ5Nj0WPqTCfjRiiAxoJy9bTSCa1wKr0ifHzqT_fDTq31i5hDEft2S_CtZFRd9vfT7vVyi5DBl-cGayV7LYy_L6WbTCTPpLNjGP34naghHzumimYnnasMwLL5wobRTaD_r3NKg2oqXCxC62nrAFw"
    const val PARANGTRITIS = "https://lh3.googleusercontent.com/aida-public/AB6AXuBZl_MAZE0vw-zzBMqPMHcy65BoAYnAVppNcxeKs_65nPVNhl8FZwBjR6xiBKK5B_y_6TNMLf-RPyI_yAJGlA8kDkwoFaRypDK--gymQCB5nJCov7I395QX2oOw8E9SvH4S5zfV5FpLUnnhST6U0OywiMfjLdr-WJLBLM3TLbvNiamFhg0adS1oi-0A-rhSdYsCdEhQ9ZodTAd1KhXuu3Nt5pf5v5GFw7cFGTgzTg"
    const val HEHA = "https://lh3.googleusercontent.com/aida-public/AB6AXuByg7pzh8ehAChCe0DJupslsUSC7BOY2MvPGyEf7Dc0syf1sDO_IzA4ln064VMWeMBc5lXtMJgX1nVCYYqQZM_79w0HvvJqTHXhpEKGezEMpxCjEgtzJuvtKK7I99HVlBScZoQNCw4yEMuuvcBMWFxFSMi1KQ0Y61ZecTwaZ-nXoqJtxnSuaBORijq3wQZtZ2mqk7hm6RkMP5OPbFDPRSQ1g43BbOt8ZvtcuYYocQ"
    const val TAMAN_SARI = "https://lh3.googleusercontent.com/aida-public/AB6AXuAQK1ceukiD6jOxBjmf6g7EbLnmVcelGD3B15iLbt-u_sAoOqz-E5igpQnORhI7Jug1QKZTmi_V17RUhHgA-JDcosJuS2mimTC4LNyH0u7Vg0PGCabMrw-gi4kyPGIyvueEOvE_GKdkAThXrgsTLyna1aKqmZoGVU1vEi1fltn9nTPTv4ESYuK2TFwlCYMbu5SAbnk3xKl4JgxEto0gx5N_Gmb7FoxfMJ3T-C4Tig"
    const val BATURRADEN = "https://lh3.googleusercontent.com/aida-public/AB6AXuBElTfZrgPjvnQ9k0JZh1EuQxhPjfGiIf_ikScild_pq9tLYpJRS6DJ0IwQdRxqnjpltu9jVuW-qI2JVlDT4BeDhjwLpClVzGuy0lYpH5dMtl1yS994QUMendXNG_X1683Eam7Z_u_sKWOY-KN8A5rvl4n0PWvH7lC5dil5QpIfQpIDrjYKBq-9xPi9a4JjRU9To4GewoyDqS9l-SG20exQSa7wOBCmmwjulMULSQ"
    const val MALIOBORO = "https://lh3.googleusercontent.com/aida-public/AB6AXuA_7vU8oln2OCwHnOR9Eq2SMf7C5TCA_eSXXq6_ImHl600VQIB_nmh2ey4hT5KEPj5CDt6tRha3mYAsFPazgkXwHYc4RNvDjLpHR_hnaEcJYqxaOKFXs98LHX0Mk-o-LfDSj7I15JI5TTtM71GycilahibWjNWG9LNQIBZy8eLzOiSEXiV5DAgsqo_vAgw5xYsyy50oz78PJJu9n01335OPodfnSVcJ81sOO60rnA"
    const val AVATAR = "https://lh3.googleusercontent.com/aida-public/AB6AXuBVikfS8AnaAlcXzeRIF63T2FPnkS8qaljbcrt7zBCSK_nFrP3Yyv9MWYdncGZclZwF_Sj_MfeygMgXQVgM-a4YhO66_TXyjE744aX3uwo6gGPqEBPlj6VXsYbY_txNvlHY3V8ggiLoxPVPzUYzJ3YkbOiXqCk4ctTeoIKWFOfr87MxF1JTNH4tUsDYW630ZRAAYK-sJcoXz8yzO_AJL3NDKkzoDqRKUgcKMZbwaw"
}

object DestinationCatalog {
    val items: List<Destination> = listOf(
        Destination(
            id = "borobudur",
            name = "Candi Borobudur",
            location = "Magelang, Jawa Tengah",
            category = DestinationCategory.SEJARAH,
            tagLabel = "Sejarah & Budaya",
            ticketPrice = 50_000,
            rating = 4.9,
            openingHours = "06.30 - 17.00",
            description = "Monumen Buddha terbesar di dunia peninggalan Dinasti Syailendra berlatar bukit Menoreh yang megah nan syahdu.",
            imageUrl = NusaImages.BOROBUDUR,
            latitude = -7.6080,
            longitude = 110.2038
        ),
        Destination(
            id = "parangtritis",
            name = "Pantai Parangtritis",
            location = "Bantul, D.I. Yogyakarta",
            category = DestinationCategory.ALAM,
            tagLabel = "Alam",
            ticketPrice = 15_000,
            rating = 4.8,
            openingHours = "24 Jam",
            description = "Pantai legendaris dengan gumuk pasir eksotis, deburan ombak megah Samudera Hindia, dan panorama sunset menakjubkan.",
            imageUrl = NusaImages.PARANGTRITIS,
            latitude = -8.0210,
            longitude = 110.3300
        ),
        Destination(
            id = "heha",
            name = "HeHa Sky View",
            location = "Gunungkidul, D.I. Yogyakarta",
            category = DestinationCategory.MODERN,
            tagLabel = "Wisata Modern",
            ticketPrice = 30_000,
            rating = 4.8,
            openingHours = "09.00 - 21.00",
            description = "Spot panorama ketinggian bernuansa kontemporer dengan sky bridge, balon udara, dan ragam kuliner kekinian.",
            imageUrl = NusaImages.HEHA,
            latitude = -7.8550,
            longitude = 110.5010
        ),
        Destination(
            id = "taman-sari",
            name = "Taman Sari Water Castle",
            location = "Kraton, Yogyakarta",
            category = DestinationCategory.SEJARAH,
            tagLabel = "Sejarah",
            ticketPrice = 15_000,
            rating = 4.8,
            openingHours = "09.00 - 15.00",
            description = "Bekas taman pesanggrahan dan kolam pemandian Sultan Yogyakarta yang sarat misteri lorong bawah tanah.",
            imageUrl = NusaImages.TAMAN_SARI,
            latitude = -7.8044,
            longitude = 110.3563
        ),
        Destination(
            id = "baturraden",
            name = "Baturraden Adventure Forest",
            location = "Banyumas, Jawa Tengah",
            category = DestinationCategory.ALAM,
            tagLabel = "Alam",
            ticketPrice = 25_000,
            rating = 4.8,
            openingHours = "08.00 - 17.00",
            description = "Kawasan ekowisata sejuk lereng Gunung Slamet lengkap dengan canopy trail, river tubing, dan area kemah rimba.",
            imageUrl = NusaImages.BATURRADEN,
            latitude = -7.3110,
            longitude = 109.2350
        ),
        Destination(
            id = "malioboro",
            name = "Jalan Malioboro",
            location = "Pusat Kota Yogyakarta",
            category = DestinationCategory.KULINER,
            tagLabel = "Budaya & Kuliner",
            ticketPrice = 0,
            rating = 4.9,
            openingHours = "24 Jam",
            description = "Jantung kota budaya dengan pedestrian luas, jajanan khas angkringan, seniman jalanan, serta sentra cinderamata.",
            imageUrl = NusaImages.MALIOBORO,
            latitude = -7.7928,
            longitude = 110.3644
        )
    )
}
