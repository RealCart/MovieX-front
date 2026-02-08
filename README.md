# MovieSearchApp — Feature-first + Dagger(Hilt) + Compose + MVVM + Clean

## Модули
- feature/search — поиск
- feature/auth — login/register
- feature/favorites — избранное
- core/domain — модели, интерфейсы, usecases
- core/data — retrofit/dto/datastore, реализации repo, Hilt DI
- core/ui — тема + shimmer

## BASE_URL
В `app/build.gradle.kts`:
`resValue("string", "base_url", "http://10.0.2.2:3000/")` (эмулятор)
Для телефона поменяй на IP ПК, например: `http://192.168.1.5:3000/`
