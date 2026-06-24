package com.cinema.app.data.repository

import com.cinema.app.data.model.*

/**
 * In-memory fake data source that simulates a remote API.
 * Uses gradient colors (posterColorTop/Bottom) instead of real image URLs.
 */
object FakeMovieDataSource {

    val movies = listOf(
        Movie(
            id = "1",
            title = "Dune: Phần Hai",
            originalTitle = "Dune: Part Two",
            genres = listOf("Khoa học viễn tưởng", "Phiêu lưu", "Sử thi"),
            durationMinutes = 166,
            rating = 8.6f,
            description = "Paul Atreides hợp nhất với Chani và người Fremen trong khi trên con đường trả thù " +
                    "những kẻ đã tiêu diệt gia đình mình. Đối mặt với lựa chọn giữa tình yêu và " +
                    "số phận của vũ trụ, Paul Atreides phải ngăn chặn một tương lai khủng khiếp " +
                    "mà chỉ mình anh có thể nhìn thấy.",
            posterColorTop = 0xFF1A1A2E,
            posterColorBottom = 0xFF8B6914,
            isNowPlaying = true,
            releaseDate = "01/03/2024",
            director = "Denis Villeneuve",
            cast = listOf("Timothée Chalamet", "Zendaya", "Rebecca Ferguson", "Josh Brolin"),
            ageRating = "T13"
        ),
        Movie(
            id = "2",
            title = "Godzilla x Kong: Đế Chế Mới",
            originalTitle = "Godzilla x Kong: The New Empire",
            genres = listOf("Hành động", "Khoa học viễn tưởng", "Phiêu lưu"),
            durationMinutes = 115,
            rating = 7.1f,
            description = "Hai titan huyền thoại, Godzilla và Kong, phải đối mặt với một mối đe dọa " +
                    "khổng lồ ẩn sâu bên trong thế giới của chúng ta, thách thức sự tồn tại của " +
                    "cả loài người lẫn các titan.",
            posterColorTop = 0xFF0D3B66,
            posterColorBottom = 0xFF0A7A3F,
            isNowPlaying = true,
            releaseDate = "29/03/2024",
            director = "Adam Wingard",
            cast = listOf("Rebecca Hall", "Brian Tyree Henry", "Dan Stevens", "Kaylee Hottle"),
            ageRating = "T13"
        ),
        Movie(
            id = "3",
            title = "Deadpool & Wolverine",
            originalTitle = "Deadpool & Wolverine",
            genres = listOf("Siêu anh hùng", "Hài", "Hành động"),
            durationMinutes = 127,
            rating = 8.2f,
            description = "Deadpool bước vào Đa Vũ Trụ Marvel và gặp một Wolverine đang trong trạng thái " +
                    "chán nản. Cùng nhau, họ phải chiến đấu để cứu vũ trụ của Deadpool khỏi bị " +
                    "xóa sổ bởi TVA và kẻ thù mới đầy nguy hiểm.",
            posterColorTop = 0xFF8B0000,
            posterColorBottom = 0xFF1A1A1A,
            isNowPlaying = true,
            releaseDate = "26/07/2024",
            director = "Shawn Levy",
            cast = listOf("Ryan Reynolds", "Hugh Jackman", "Emma Corrin", "Jennifer Garner"),
            ageRating = "C18"
        ),
        Movie(
            id = "4",
            title = "Alien: Romulus",
            originalTitle = "Alien: Romulus",
            genres = listOf("Kinh dị", "Khoa học viễn tưởng", "Giật gân"),
            durationMinutes = 119,
            rating = 7.6f,
            description = "Một nhóm thanh niên thực dân không gian, khi khám phá một trạm không gian " +
                    "bị bỏ hoang, phải đối mặt với dạng sống đáng sợ nhất trong vũ trụ — Xenomorph.",
            posterColorTop = 0xFF1C2833,
            posterColorBottom = 0xFF0B3D2E,
            isNowPlaying = false,
            releaseDate = "16/08/2024",
            director = "Fede Álvarez",
            cast = listOf("Cailee Spaeny", "David Jonsson", "Archie Renaux", "Isabela Merced"),
            ageRating = "C18"
        ),
        Movie(
            id = "5",
            title = "Inside Out 2",
            originalTitle = "Inside Out 2",
            genres = listOf("Hoạt hình", "Gia đình", "Hài", "Tâm lý"),
            durationMinutes = 100,
            rating = 7.9f,
            description = "Riley bước vào tuổi teen, và Trụ Sở Cảm Xúc phải mở rộng để chào đón " +
                    "những cảm xúc mới đáng sợ hơn, đặc biệt là Anxiety (Lo lắng) — người sẽ " +
                    "thay đổi mọi thứ mà Riley từng biết về chính mình.",
            posterColorTop = 0xFFFF6B35,
            posterColorBottom = 0xFFFFD700,
            isNowPlaying = false,
            releaseDate = "14/06/2024",
            director = "Kelsey Mann",
            cast = listOf("Amy Poehler", "Maya Hawke", "Kensington Tallman", "Liza Lapira"),
            ageRating = "P"
        ),
        Movie(
            id = "6",
            title = "Wicked",
            originalTitle = "Wicked",
            genres = listOf("Nhạc kịch", "Tình cảm", "Giả tưởng"),
            durationMinutes = 160,
            rating = 8.0f,
            description = "Câu chuyện về tình bạn phi thường giữa Elphaba — phù thủy xanh lá bị xã hội " +
                    "xa lánh — và Glinda — phù thủy xinh đẹp được mọi người yêu mến. Hai người " +
                    "chia sẻ hành trình trước khi số phận chia cắt họ mãi mãi.",
            posterColorTop = 0xFF1B5E20,
            posterColorBottom = 0xFFAD1457,
            isNowPlaying = false,
            releaseDate = "22/11/2024",
            director = "Jon M. Chu",
            cast = listOf("Cynthia Erivo", "Ariana Grande", "Jonathan Bailey", "Jeff Goldblum"),
            ageRating = "P"
        )
    )

    fun getShowTimes(movieId: String): List<ShowTime> {
        val today = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        val tomorrow = java.time.LocalDate.now().plusDays(1).format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        
        return listOf(
        ShowTime(
            id = "${movieId}_st1",
            movieId = movieId,
            cinemaName = "CGV Vincom Center",
            hall = "Phòng 3 - 2D",
            date = today,
            time = "10:00",
            price = 90000.0,
            availableSeats = 42,
            totalSeats = 100
        ),
        ShowTime(
            id = "${movieId}_st2",
            movieId = movieId,
            cinemaName = "CGV Vincom Center",
            hall = "Phòng 5 - 4DX",
            date = today,
            time = "13:30",
            price = 150000.0,
            availableSeats = 20,
            totalSeats = 80
        ),
        ShowTime(
            id = "${movieId}_st3",
            movieId = movieId,
            cinemaName = "Lotte Cinema Landmark",
            hall = "Phòng 1 - 2D",
            date = today,
            time = "16:00",
            price = 95000.0,
            availableSeats = 65,
            totalSeats = 120
        ),
        ShowTime(
            id = "${movieId}_st4",
            movieId = movieId,
            cinemaName = "Lotte Cinema Landmark",
            hall = "Phòng 2 - Premium",
            date = today,
            time = "19:30",
            price = 200000.0,
            availableSeats = 15,
            totalSeats = 60
        ),
        ShowTime(
            id = "${movieId}_st5",
            movieId = movieId,
            cinemaName = "Galaxy Cinema Tân Bình",
            hall = "Phòng 7 - 2D",
            date = today,
            time = "21:00",
            price = 85000.0,
            availableSeats = 80,
            totalSeats = 140
        ),
        ShowTime(
            id = "${movieId}_st6",
            movieId = movieId,
            cinemaName = "Galaxy Cinema Tân Bình",
            hall = "Phòng 8 - IMAX",
            date = tomorrow,
            time = "09:30",
            price = 180000.0,
            availableSeats = 30,
            totalSeats = 100
        )
        )
    }

    fun getSeatLayout(showTimeId: String): List<Seat> {
        val seats = mutableListOf<Seat>()
        // Pre-occupied seat labels (simulating already-booked seats)
        val occupiedLabels = setOf("A3", "A4", "B5", "B6", "C2", "D7", "D8", "E4", "E5", "F3", "G2", "G3")

        // Rows A-D: Regular (10 seats each)
        // Rows E-F: VIP (10 seats each)
        // Rows G-H: Couple (8 seats each)
        val rowSeats = mapOf(
            'A' to (SeatType.REGULAR to 10),
            'B' to (SeatType.REGULAR to 10),
            'C' to (SeatType.REGULAR to 10),
            'D' to (SeatType.REGULAR to 10),
            'E' to (SeatType.VIP to 10),
            'F' to (SeatType.VIP to 10),
            'G' to (SeatType.COUPLE to 8),
            'H' to (SeatType.COUPLE to 8),
        )

        rowSeats.forEach { (row, config) ->
            val (type, count) = config
            for (num in 1..count) {
                val label = "$row$num"
                seats.add(
                    Seat(
                        id = "${showTimeId}_$label",
                        row = row,
                        number = num,
                        type = type,
                        status = if (label in occupiedLabels) SeatStatus.OCCUPIED else SeatStatus.AVAILABLE
                    )
                )
            }
        }
        return seats
    }
}
