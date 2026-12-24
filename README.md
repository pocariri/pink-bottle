# Pink Bottle

구매자, 판매자, 관리자가 함께 쓰는 커피 전문 쇼핑몰입니다.
부트캠프(넥사크로 기반 웹 개발 과정) 최종 프로젝트로, 기획부터 화면, 서버, DB 설계까지 혼자 만들었습니다.

- 기간: 2024.12 ~ 2025.02 (9주)
- 인원: 1인

![메인 화면](docs/images/main.jpg)

## 기술 스택

| 구분 | 사용 기술 |
|---|---|
| 화면 | Nexacro N |
| 서버 | Java 8, 전자정부 표준프레임워크(Spring MVC), MyBatis |
| DB | MariaDB 10.6 |
| 실행 환경 | Tomcat 9, Maven |

## 주요 기능

| 사용자 | 기능 |
|---|---|
| 구매자 | 회원가입과 로그인, 아이디와 비밀번호 찾기, 카테고리 조회와 상품 검색, 찜, 장바구니, 주문과 주문 취소, 구매 확정, 상품 후기와 문의 |
| 판매자 | 상품 등록, 수정, 삭제(이미지 첨부), 재고 관리, 주문 조회와 배송 처리, 상품 문의 답변, 카테고리별 매출 차트 |
| 관리자 | 구매자와 판매자 회원 조회, 회원 정보 수정과 삭제, 브랜드별 매출 집계 |

주문은 `장바구니 → 주문서 → 주문 생성(재고 차감) → 배송 처리(판매자) → 구매 확정(구매자) → 후기 작성` 순서로 진행됩니다.
주문 상태는 판매자의 배송 처리 여부와 구매자의 구매 확정 여부, 두 값으로 관리합니다.

## 화면

| 상품 검색 | 상품 상세 |
|---|---|
| ![상품 검색](docs/images/search.jpg) | ![상품 상세](docs/images/detail.jpg) |

| 주문과 배송 내역 | 판매자 상품 등록 |
|---|---|
| ![주문 내역](docs/images/orders.jpg) | ![판매자 화면](docs/images/seller.jpg) |

## 구조

![시스템 구조](docs/images/struct.jpg)

화면은 조회 조건이나 저장할 행을 Dataset에 담아 서버로 보내고, 서버는 결과를 Dataset으로 돌려줍니다.
서버는 Controller, Service, Mapper 3계층으로 나눴습니다.

![ERD](docs/images/erd.jpg)

테이블은 회원(`co_member`), 상품(`co_product`), 주문(`co_purchase`), 후기(`co_review`), 문의(`co_qna`), 찜(`co_wishlist`), 장바구니(`co_cart`) 7개입니다.

## 구현 내용

- **여러 행 일괄 저장**: 화면에서 추가, 수정, 삭제한 행을 한 번에 받아 행의 상태 값에 따라 INSERT, UPDATE, DELETE로 나눠 처리합니다.
- **조건에 따른 SQL**: MyBatis 동적 SQL로 조회 조건이 있을 때만 WHERE 절이 붙도록 작성했습니다.
- **매출 집계**: 주문 테이블을 카테고리와 브랜드 기준으로 묶어 합계를 구하고, 판매자와 관리자 화면의 차트로 보여 줍니다.

## 폴더

```
server/
  java/com/edupack/edu/
    web/NexaEduController.java          요청 주소와 Dataset 입출력
    service/NexaEduService.java         서비스 인터페이스
    service/impl/NexaEduServiceImpl.java 업무 처리
    service/mapper/NexaEduMapper.java   MyBatis 매퍼 인터페이스
    vo/NexaEduVO.java
  mapper/NexaEdu_Mapper.xml             SQL
nexacro/
  Frame/    구매자 화면과 관리자 화면 (.xfdl)
  Seller/   판매자 화면의 프레임
  Temp/     마이페이지, 주문, 상품, 후기, 문의 등 하위 화면
docs/images/ 화면 사진
```

## 이 저장소에 대해

- 개발 당시에는 Git을 쓰지 않아 커밋 이력이 없습니다. 2026년 12월에 제가 작성한 코드만 골라 올렸습니다.
- 서버 코드는 교육 과정에서 받은 예제 프로젝트 위에 작성했습니다. `NexaEduController`, `NexaEduServiceImpl`, `NexaEdu_Mapper.xml`의 앞부분에 있는 사원(`Emp`)과 부서, 코드 조회 부분은 과정에서 제공된 예제이고, 회원(`saveMember`)부터가 직접 작성한 부분입니다.
- 판매자 화면의 틀(`Seller/Frame_Left`, `Frame_Mdi`, `Frame_Top`)은 과정에서 제공된 화면 틀을 가져와 판매자용으로 고쳐 썼습니다.
- 넥사크로 라이브러리와 런타임, 전자정부 프레임워크 설정, 교육 과정 자료는 포함하지 않았습니다. 그래서 이 저장소만으로는 실행되지 않습니다.
- 교육장 내부 서버 주소는 `localhost`로 바꿨습니다.

## 개선 사항

- **비밀번호 저장**: 비밀번호를 그대로 저장했습니다. 단방향 해시로 저장하고, 비밀번호 찾기는 재설정 방식으로 바꿔야 합니다.
- **주문과 재고**: 주문 저장과 재고 차감을 별도 요청으로 처리했습니다. 하나의 트랜잭션으로 묶고, 재고가 부족하면 주문 전체를 취소하도록 해야 합니다.
- **테이블 설계**: 장바구니와 찜에 상품 정보를 복사해 저장했습니다. 상품 번호만 참조하게 바꿔 가격이 바뀌어도 값이 어긋나지 않게 해야 합니다.
