# Forbs Hazard — Android

Android-клиент виртуальной панели звуковых сигналов Forbs Hazard. Java / Android WebView. Не VPN-клиент.

[Скачать APK](https://github.com/axmaripods8492/Forbs-Hazard/releases/latest) · [Сборки](https://github.com/axmaripods8492/Forbs-Hazard/actions)

- Android 6.0+ (API 23), современный Android System WebView.
- Сайт: https://hazard.forbsvpn.lol/hazard/
- Новости: https://t.me/ForbsHazard
- Канал: https://t.me/ForbsVPN
- Бот: https://t.me/forbsvpn_bot

Тёмная тема, нативное меню, повтор загрузки, системная медиагромкость. Звуки и вход реализованы сайтом. Требуются интернет и действующий HTTPS; офлайн-режима и проверки VPN-подписки нет. Не включает исходники стороннего сайта или его аудиофайлы. Используйте звуки безопасно, не имитируя реальные экстренные ситуации.

## Сборка
JDK 17, Android SDK 35, Gradle 8.9.
`gradle :app:assembleDebug :app:lintDebug`

GitHub Actions собирает и проверяет подпись APK, публикует артефакт и релиз после успешной сборки main. Debug APK подписан тестовым ключом; для обновлений без переустановки необходим постоянный ключ подписи. Компиляция и проверка на устройстве должны подтверждаться отдельно.
