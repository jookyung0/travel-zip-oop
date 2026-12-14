public class TravelArchiveSeed {

    public static void load(PortfolioBuildService service) {
        // 1. Hong Kong (10)
        service.registerCity(new CityGallery(
                "Hong Kong", "hk",
                "Hong Kong — Pastel Estates & Neon Harbour",
                "파스텔빛 아파트 단지와 빨간 택시, 빅토리아 피크의 짙은 밤안개까지 다채로운 색감이 겹쳐진 기록.",
                22.3193, 114.1694
        ));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_09.jpg", "📍 홍콩 초이홍 아파트 농구장", "파스텔 무지개빛 아파트와 파란 농구장 바닥이 어우러져 영화의 한 장면 같았던 오후."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_15.jpg", "📍 홍콩 빅토리아 피크 전망대", "낮게 깔린 밤안개 사이로 빅토리아 하버의 고층 빌딩 불빛이 보석처럼 번지던 순간."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_08.jpg", "📍 홍콩 로컬 차찬텡 창가 자리", "초록빛 창틀 너머 골목 풍경을 바라보며 달콤한 프렌치토스트와 밀크티를 즐긴 아침."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_13.jpg", "📍 홍콩 센트럴 트램 거리", "높은 빌딩 숲 사이로 민트빛 2층 트램과 빨간 택시가 나란히 지나가는 홍콩 특유의 리듬."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_10.jpg", "📍 홍콩 초이홍역 무지개 타일", "작은 모자이크 타일이 일곱 빛깔로 이어진 벽면 앞에서 발걸음을 멈추고 남긴 색감 기록."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_07.jpg", "📍 홍콩 몽콕 꽃시장", "연두빛 차양 아래 노랑·분홍 꽃다발과 보라색 화분이 아기자기하게 모여 있던 골목."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_12.jpg", "📍 홍콩 센트럴 대관람차", "뭉게구름 아래 붉은 캐빈이 천천히 회전하던 하버프론트 산책길의 여유로운 풍경."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_11.jpg", "📍 홍콩 소품샵 기념품 마그넷", "지하철 역명판부터 에그타르트까지 홍콩의 귀여운 디테일들이 가득 모여 있던 벽면."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_06.jpg", "📍 홍콩 침사추이 캔턴로드", "흐린 하늘 아래에서도 선명하게 눈에 들어오던 캔턴로드 표지판과 클래식한 빨간 택시."));
        service.addPhotoToCity("Hong Kong", new PhotoEntry("Hong Kong", "hk", "KakaoTalk_20261130_000328540_14.jpg", "📍 홍콩 센트럴 야경 거리", "야자수 가로수와 육교, 빛나는 마천루가 어우러져 이국적인 밤공기를 느끼게 해준 길."));

        // 2. Shanghai (6)
        service.registerCity(new CityGallery(
                "Shanghai", "sh",
                "Shanghai — Oriental Pearl & Zootopia Dusk",
                "황푸강 위로 번지는 네온 야경과 해 질 녘 디즈니랜드 주토피아 거리의 생동감을 담은 장면들.",
                31.2304, 121.4737
        ));
        service.addPhotoToCity("Shanghai", new PhotoEntry("Shanghai", "sh", "KakaoTalk_20261130_000328540_03.jpg", "📍 상하이 와이탄 강변 산책로", "화려하게 빛나는 루자쭈이 스카이라인을 배경으로 노란 머플러를 두르고 남긴 밤의 기록."));
        service.addPhotoToCity("Shanghai", new PhotoEntry("Shanghai", "sh", "KakaoTalk_20261130_000328540_04.jpg", "📍 상하이 동방명주 & 중산동1로", "분홍빛 조명이 켜진 동방명주와 분주한 밤거리의 가로등 불빛이 어우러진 시선."));
        service.addPhotoToCity("Shanghai", new PhotoEntry("Shanghai", "sh", "KakaoTalk_20261130_000328540.jpg", "📍 상하이 디즈니랜드 주토피아", "해 질 녘 어스름한 하늘 아래 애니메이션 속 도시가 그대로 펼쳐진 주토피아 광장."));
        service.addPhotoToCity("Shanghai", new PhotoEntry("Shanghai", "sh", "KakaoTalk_20261130_000328540_02.jpg", "📍 주토피아 닉 & 주디 오피스", "신문 스크랩부터 당근 펜까지 작은 소품 하나하나 디테일이 살아 있던 주토피아 경찰서."));
        service.addPhotoToCity("Shanghai", new PhotoEntry("Shanghai", "sh", "KakaoTalk_20261130_000805354_02.jpg", "📍 상하이 푸동 루자쭈이 야경", "황푸강 수면 위로 붉고 푸른 빌딩 조명이 물감처럼 번지던 상하이의 화려한 밤."));
        service.addPhotoToCity("Shanghai", new PhotoEntry("Shanghai", "sh", "KakaoTalk_20261130_000328540_01.jpg", "📍 상하이 디즈니랜드 주토피아 거리", "기린 전용 러닝머신이 보이는 창문과 빈티지한 가로등 불빛이 켜지던 저녁 무렵."));

        // 3. Tokyo (6)
        service.registerCity(new CityGallery(
                "Tokyo", "ty",
                "Tokyo — Blue Hour Towers & Winter Lights",
                "노을과 블루아워 사이의 도쿄타워, 시부야의 반짝이는 불빛과 롯폰기의 푸른 일루미네이션.",
                35.6762, 139.6503
        ));
        service.addPhotoToCity("Tokyo", new PhotoEntry("Tokyo", "ty", "KakaoTalk_20261130_000805354_04.jpg", "📍 도쿄 시바공원 & 도쿄타워", "깊어가는 남색 밤하늘 아래 따뜻한 주홍빛 조명이 켜지며 선명해진 도쿄타워의 실루엣."));
        service.addPhotoToCity("Tokyo", new PhotoEntry("Tokyo", "ty", "KakaoTalk_20261130_000805354_05.jpg", "📍 도쿄 아자부다이 힐즈 인근 거리", "노을빛이 유리 건물에 반사되던 오후, 빌딩 숲 사이로 빼꼼히 모습을 드러낸 도쿄타워."));
        service.addPhotoToCity("Tokyo", new PhotoEntry("Tokyo", "ty", "KakaoTalk_20261130_000805354_03.jpg", "📍 도쿄 롯폰기 케야키자카", "가로수마다 푸르고 은빛인 전구가 별빛처럼 내려앉아 겨울밤을 환하게 밝히던 언덕길."));
        service.addPhotoToCity("Tokyo", new PhotoEntry("Tokyo", "ty", "KakaoTalk_20261130_000805354_08.jpg", "📍 도쿄 시부야 스크램블 교차로", "높은 전망대에서 내려다본 수많은 사람들과 화려한 전광판이 만들어내는 도시의 에너지."));
        service.addPhotoToCity("Tokyo", new PhotoEntry("Tokyo", "ty", "KakaoTalk_20261130_000805354_06.jpg", "📍 도쿄 밤 기차와 플랫폼", "조용한 밤 선로 위를 스쳐 지나가는 붉은 열차와 플랫폼의 따뜻한 불빛이 담긴 한 컷."));
        service.addPhotoToCity("Tokyo", new PhotoEntry("Tokyo", "ty", "KakaoTalk_20261130_000805354_07.jpg", "📍 도쿄 시부야 스카이 야경", "끝없이 이어지는 도심의 불빛과 도로 위 자동차 궤적이 반짝이던 높은 곳에서의 시선."));

        // 4. Osaka (5)
        service.registerCity(new CityGallery(
                "Osaka", "os",
                "Osaka — Riverside Cafes & Vivid Nights",
                "나카노시마 강변 카페의 여유로운 낮과 도톤보리의 활기찬 불빛, 슈퍼 닌텐도 월드의 원색.",
                34.6937, 135.5023
        ));
        service.addPhotoToCity("Osaka", new PhotoEntry("Osaka", "os", "KakaoTalk_20261130_000328540_18.jpg", "📍 오사카 나카노시마 카페 & ISLAND", "붉은 벽돌의 중앙공회당을 마주 보며 상큼한 자몽 에이드와 말차 라떼를 즐긴 강변 테라스."));
        service.addPhotoToCity("Osaka", new PhotoEntry("Osaka", "os", "KakaoTalk_20261130_000328540_16.jpg", "📍 오사카 도톤보리 강변 산책로", "노란 제등이 길게 늘어서고 물결 위로 불빛이 일렁이던 오사카의 가장 활기찬 저녁."));
        service.addPhotoToCity("Osaka", new PhotoEntry("Osaka", "os", "KakaoTalk_20261130_000328540_20.jpg", "📍 오사카 유니버설 스튜디오 재팬", "맑은 하늘 아래 게임 속 세상이 입체적으로 펼쳐져 동심으로 돌아갔던 슈퍼 닌텐도 월드."));
        service.addPhotoToCity("Osaka", new PhotoEntry("Osaka", "os", "KakaoTalk_20261130_000328540_19.jpg", "📍 오사카 나카노시마 강변 공원", "해 질 녘 은은한 금빛 윤슬과 초록 나무들이 어우러져 도심 속에서 잠시 숨을 고른 산책길."));
        service.addPhotoToCity("Osaka", new PhotoEntry("Osaka", "os", "KakaoTalk_20261130_000328540_17.jpg", "📍 오사카 도톤보리 글리코상", "거대한 네온 간판들과 웃음소리 가득한 인파 속에서 오사카 여행의 밤을 실감하던 순간."));

        // 5. Jeju & Moments (3)
        service.registerCity(new CityGallery(
                "Jeju & Moments", "mm",
                "Jeju & Moments — Green Hills & Sunlit Tables",
                "제주도 안친오름의 선명한 초록 언덕과 햇살이 부서지는 윤슬, 오후의 식물 카페 조각들.",
                33.4996, 126.5312
        ));
        service.addPhotoToCity("Jeju & Moments", new PhotoEntry("Jeju & Moments", "mm", "KakaoTalk_20261130_000805354.jpg", "📍 제주도 안친오름", "부드러운 능선을 따라 펼쳐진 선명한 초록빛 풀밭과 맑은 하늘 위 몽글몽글 피어난 구름."));
        service.addPhotoToCity("Jeju & Moments", new PhotoEntry("Jeju & Moments", "mm", "KakaoTalk_20261130_000328540_21.jpg", "📍 햇살 부서지는 윤슬", "잔잔한 푸른 물결 위로 햇빛이 작은 별처럼 촘촘하게 반짝이던 기분 좋은 오후의 시선."));
        service.addPhotoToCity("Jeju & Moments", new PhotoEntry("Jeju & Moments", "mm", "KakaoTalk_20261130_000328540_22.jpg", "📍 햇살 가득한 식물 카페", "초록 잎사귀 사이로 스며든 오후의 그림자와 시원한 커피 두 잔이 놓인 따뜻한 테이블."));
    }
}