# KUIT 서버 파트 11주차 · 배달 앱 REST API 개발

배달 앱에서 관심 있는 화면 한두 개를 골라 그 화면에 필요한 **REST API 6개**를 직접 설계하고 구현합니다. 각 기능의 입력값과 응답부터 정해보세요. [11주차 미션 노션](https://app.notion.com/p/0ef664a49c4a8385996801cf28ebb825)

## 1. 기능 고르기

리뷰 화면이라면 **가게 상세 조회, 가게 리뷰 목록 조회, 리뷰 한 건 조회, 리뷰 작성, 리뷰 수정, 리뷰 삭제**로 6개를 구성할 수 있습니다. 메뉴나 찜 등 관심 있는 기능으로 바꿔도 됩니다.

- GET, POST, PUT, PATCH, DELETE 중 기능에 맞는 메서드를 **3종류 이상** 사용합니다.
- 메서드와 경로 패턴이 같으면 API 1개입니다. 같은 목록에서 정렬 기준, 필터, 페이지 번호만 바꾼 요청은 한 개로 셉니다.
- 노션의 설계 템플릿에 기능, 메서드, URI, 필요한 입력값, 성공 응답을 적습니다.
- 선택한 기능에 필요한 필드만 정하세요. ERD 제출, 결제 연동, 인증 구현은 과제 범위에서 제외합니다.

## 2. 프로젝트 실행

JDK 21과 MySQL을 사용합니다. IntelliJ에서는 Project SDK와 Gradle JVM을 모두 21로 선택하세요. Gradle은 포함된 Wrapper로 실행합니다.

1. MySQL에서 실습 전용 DB를 만듭니다.
   ```sql
   CREATE DATABASE kuit11 DEFAULT CHARACTER SET utf8mb4;
   ```
2. IntelliJ의 BaeminApplication 실행 설정에 아래 환경변수를 입력하거나, 터미널에서 서버를 실행할 경우 해당 셸에 설정합니다. DB 계정에는 실습 DB의 테이블을 생성·수정할 권한이 필요합니다.

   | 환경변수 | 값 |
   |---|---|
   | DATASOURCE_USERNAME | 본인 MySQL 사용자 이름 |
   | DATASOURCE_PASSWORD | 본인 MySQL 비밀번호 |
   | DATASOURCE_URL_LOCAL | 기본값은 `jdbc:mysql://localhost:3306/kuit11`. 주소나 DB명이 다를 때 지정 |

3. IntelliJ에서 BaeminApplication을 실행하거나 프로젝트 루트에서 아래 명령을 실행합니다.
   ```sh
   ./gradlew bootRun
   ```
   Windows PowerShell은 `.\gradlew.bat bootRun`을 사용합니다. 기본 주소는 `http://localhost:8080`입니다. 첫 실행에는 Gradle과 의존성을 내려받기 위한 인터넷 연결이 필요합니다.
4. 테스트는 `./gradlew test`로 실행합니다. 테스트는 메모리 H2를 사용하므로 MySQL 계정 설정 없이 실행할 수 있습니다.

## 3. 제공하는 참고 코드

아래 회원 API는 동작 예시이며 **직접 구현할 6개에서 제외**합니다.

| 메서드 | 경로 | 입력 및 성공 응답 |
|---|---|---|
| POST | /members | 이메일·비밀번호·전화번호, 선택 닉네임 → 201, 회원 ID |
| POST | /members/login | 이메일·비밀번호 → 200, 회원 ID |
| GET | /members/{memberId} | 회원 ID → 200, 회원 정보 |

회원 가입 본문 예시 (`Content-Type: application/json`)

```json
{"email":"student@example.com","password":"practice123","phoneNumber":"010-1234-5678","nickname":"쿠잇"}
```

가입 응답의 `result`가 새 회원의 ID입니다. 이 값을 회원 조회 경로에 넣어 호출해보세요. 로그인 예제는 이메일과 비밀번호를 확인해 회원 ID를 반환하며 토큰을 발급하지 않습니다.

`MemberController → MemberService → MemberRepository` 순서로 읽으면 요청부터 저장까지 따라갈 수 있습니다. 오류 응답은 `GlobalExceptionHandler`에서 확인하세요. 가게 엔티티 `Restaurant`은 제공되며, 가게 API와 선택한 기능에 필요한 데이터·코드는 직접 작성합니다.

## 4. 구현 및 확인

- 상세 조회·수정 대상 ID는 경로로 받습니다. 등록·수정 데이터는 요청 DTO와 `@RequestBody`로 받고 응답에는 화면에 필요한 필드를 담습니다.
- `@Valid`와 필드 제약을 적용합니다. 필수 값을 비운 요청 등 잘못된 입력 한 건에서 실제 HTTP **400**과 오류 본문을 확인합니다.
- 존재하지 않는 ID로 조회하거나 수정하는 요청 한 건에서 실제 HTTP **404**와 오류 본문을 확인합니다.
- 생성·수정·삭제 시 함께 반영돼야 하는 작업의 서비스 트랜잭션 범위를 확인합니다.
- 선택 연습으로 목록 조회에 검색 조건이나 페이징을 추가할 수 있습니다.

## 5. 제출

1. GitHub PR 본문에 직접 구현한 API 6개의 **메서드·URI·기능 설명**을 표로 적습니다.
2. Postman 또는 Swagger 중 하나를 골라 6개 API를 직접 호출합니다. API마다 요청 경로와 입력값, 실제 성공 상태 코드와 응답 예시를 기록합니다. 전체 문서에 위의 400·404 사례를 한 건씩 포함해주세요.
3. 게시한 문서 URL을 **11주차 미션 노션**에 첨부하고 팀원이 링크를 열 수 있는지 확인합니다. Postman은 별도 서버 설정 없이 사용할 수 있으며, Swagger를 선택하면 프로젝트에 직접 설정합니다.
