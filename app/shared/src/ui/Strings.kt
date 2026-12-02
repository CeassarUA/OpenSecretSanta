package com.usuallycoding.opensecretsanta.ui

/**
 * The Ukrainian form of a word after [count]: [one] for 1, 21, 31..., [few] for 2-4, 22-24..., [many] for the rest
 * (0, 5-20, 25-30..., and every number ending in 11-14).
 */
internal fun plural(count: Int, one: String, few: String, many: String): String {
    val lastTwo = count % 100
    val last = count % 10
    return when {
        lastTwo in 11..14 -> many
        last == 1 -> one
        last in 2..4 -> few
        else -> many
    }
}

/** Every sentence the app shows on its own, in one place so a later translation has one place to start. */
object Strings {
    const val APP_NAME = "Open Secret Santa"

    const val USERNAME = "Ім’я користувача"
    const val PASSWORD = "Пароль"
    const val SHOW_PASSWORD = "Показати пароль"
    const val HIDE_PASSWORD = "Приховати пароль"
    const val SIGN_IN = "Увійти"
    const val SIGN_OUT = "Вийти"
    fun version(value: String) = "Версія $value"
    const val APPEARANCE = "Вигляд"
    const val NOTIFICATIONS = "Сповіщення"
    const val NOTIFICATIONS_THIS_DEVICE = "Сповіщення на цьому пристрої"
    const val NOTIFICATIONS_THIS_DEVICE_NOTE = "Отримувати тут сповіщення, коли щось відбувається"
    const val NOTIFICATIONS_ANNOUNCEMENTS = "Оголошення"
    const val NOTIFICATIONS_ANNOUNCEMENTS_NOTE = "Повідомлення від організатора, додавання до групи та проведення жеребкування"
    const val NOTIFICATIONS_DAILY = "Щоденний підсумок"
    const val NOTIFICATIONS_DAILY_NOTE = "Одне сповіщення щодня о 20:00, якщо у ваших групах щось змінилося"
    const val NOTIFICATIONS_SERVER_OFF = "На цьому сервері сповіщення недоступні."
    const val NOTIFICATIONS_UNSUPPORTED = "Цей пристрій або браузер не підтримує сповіщення."
    const val NOTIFICATIONS_BLOCKED = "Сповіщення для цього застосунку заблоковано, і Android більше не питатиме. Дозвольте їх у налаштуваннях сповіщень застосунку, потім поверніться сюди й увімкніть цей перемикач."
    const val NOTIFICATIONS_OPEN_SETTINGS = "Відкрити налаштування"
    const val NOTIFICATIONS_DENIED = "Сповіщення заблоковано. Дозвольте їх для цього застосунку в налаштуваннях пристрою або браузера, а потім знову увімкніть цей перемикач."
    const val NOTIFICATIONS_DEVICE_FAILED = "Не вдалося ввімкнути сповіщення. Перевірте з’єднання та спробуйте ще раз."
    const val NOTIFICATIONS_SAVE_FAILED = "Не вдалося зберегти. Перевірте з’єднання та спробуйте ще раз."
    const val THEME_FOLLOW_DEVICE = "Як на пристрої"
    const val THEME_LIGHT = "Світла"
    const val THEME_DARK = "Темна"
    const val DYNAMIC_COLORS = "Динамічні кольори"
    const val DYNAMIC_COLORS_NOTE = "Використовувати кольори ваших шпалер"
    const val SNOW = "Нехай іде сніг"
    const val SNOW_NOTE = "Сніг падатиме поверх застосунку"
    const val SIGNING_IN = "Вхід..."
    const val STAY_SIGNED_IN = "Запам’ятати мене"

    const val SESSION_ENDED = "Сеанс завершено. Увійдіть знову."
    const val WRONG_CREDENTIALS = "Неправильне ім’я користувача або пароль."
    const val SERVER_UNREACHABLE = "Не вдалося зв’язатися із сервером. Перевірте з’єднання та спробуйте ще раз."
    fun textLength(max: Int) = "Має містити від 1 до $max ${plural(max, "символу", "символів", "символів")}."
    const val SERVER_FAILED = "На сервері сталася помилка. Спробуйте ще раз."

    fun signInPaused(minutes: Int?): String =
        if (minutes == null) {
            "Забагато спроб. Вхід тимчасово призупинено, спробуйте пізніше."
        } else {
            "Забагато спроб. Вхід призупинено приблизно на $minutes ${plural(minutes, "хвилину", "хвилини", "хвилин")}."
        }

    const val CHANGE_PASSWORD_TITLE = "Створіть новий пароль"
    const val CHANGE_PASSWORD_INTRO = "Ваш пароль тимчасовий. Перш ніж продовжити, створіть власний."
    const val CURRENT_PASSWORD = "Поточний пароль"
    const val NEW_PASSWORD = "Новий пароль"
    const val REPEAT_PASSWORD = "Повторіть новий пароль"
    const val CHANGE_PASSWORD = "Змінити пароль"
    const val DOWNLOAD_ANDROID_APP = "Завантажити застосунок для Android"
    const val UPDATE_REQUIRED_TITLE = "Потрібне оновлення"
    const val UPDATE_REQUIRED_BODY = "Ця версія застосунку застаріла й не працює з сервером. Оновіть застосунок."
    const val UPDATE_REQUIRED_RELOAD_BODY = "Ця версія застосунку застаріла й не працює з сервером. Перезавантажте сторінку, щоб отримати нову версію."
    const val RELOAD = "Перезавантажити"
    const val DOWNLOAD_UPDATE = "Завантажити оновлення"
    const val CHANGING_PASSWORD = "Зміна..."
    const val CHANGE_PASSWORD_SHEET_INTRO = "На інших ваших пристроях буде виконано вихід."
    const val PASSWORD_CHANGED = "Пароль змінено. На інших ваших пристроях виконано вихід."
    const val PASSWORDS_DO_NOT_MATCH = "Паролі не збігаються."

    const val STATE_PENDING = "Очікує"
    const val STATE_ACTIVE = "Активна"
    const val STATE_ARCHIVED = "В архіві"
    const val STATE_PENDING_NOTE = "Організатор ще не провів жеребкування."
    const val STATE_ACTIVE_NOTE = "Жеребкування проведено."
    const val STATE_ARCHIVED_NOTE = "Цей обмін подарунками завершено."

    fun participantCount(count: Int) = "$count ${plural(count, "учасник", "учасники", "учасників")}"

    const val ADMIN_SEARCH_PEOPLE = "Пошук учасників"
    const val ADMIN_SEARCH_CLEAR = "Очистити пошук"
    const val ADMIN_NO_PERSON_MATCH = "Жоден учасник не відповідає запиту."
    const val GROUPS_SEARCH = "Пошук груп"
    const val GROUPS_SEARCH_CLEAR = "Очистити пошук"
    const val GROUPS_NO_MATCH = "Жодна група не відповідає запиту."
    const val GROUPS_NO_MATCH_CLEAR = "Скинути пошук і фільтри"
    const val GROUPS_EMPTY_TITLE = "Ви ще не входите до жодної групи."
    const val GROUPS_EMPTY_BODY = "Організатор додає людей до групи за іменем користувача. Щойно вас додадуть, група з’явиться тут."
    const val GROUP_GONE = "Ця група більше недоступна."
    const val GROUP_PARTICIPANTS = "Учасники"
    const val YOU = "ви"

    const val DELIVERY_WHY = "Санта використовує ваше ім’я та адресу, щоб надіслати подарунок, а також бачить вашу електронну пошту й телефон. Коли в цій групі проведуть жеребкування, на вашу електронну пошту надійде лист із результатом."

    /** The Gifter page's title: "Giving to bob", or "Giving to ..." until the receiver's username is known. */
    fun givingTo(receiver: String?): String = "Подарунок для ${receiver ?: "..."}"

    /** The Gifter page's first tab: "bob's Wishlist", or plain "Wishlist" until the receiver's username is known. */
    fun receiverWishlistTab(receiver: String?): String = if (receiver == null) TAB_WISHLIST else "Список бажань $receiver"

    /** The Gifter page's second tab: "Questions for bob", or plain "Questions" until the receiver's username is known. */
    fun receiverQuestionsTab(receiver: String?): String = if (receiver == null) TAB_QUESTIONS else "Запитання для $receiver"

    /** What the owner is told after "Draw the names" about the emails: "Emails sent to 8 of 11 participants. 1 failed, 2 have no email address." */
    fun emailSummary(sent: Int, failed: Int, noAddress: Int): String {
        val total = sent + failed + noAddress
        if (sent == total) return "Листи надіслано всім учасникам ($total)."
        val problems = buildList {
            if (failed > 0) add("не вдалося надіслати: $failed")
            if (noAddress > 0) add("без адреси електронної пошти: $noAddress")
        }
        val people = plural(total, "учасника", "учасників", "учасників")
        return "Листи отримали $sent з $total $people. ${problems.joinToString(", ").replaceFirstChar { it.uppercase() }}."
    }
    const val ANNOUNCE_BUTTON = "Надіслати оголошення"
    const val ANNOUNCE_TITLE_LABEL = "Заголовок"
    const val ANNOUNCE_MESSAGE_LABEL = "Повідомлення"
    const val ANNOUNCE_SEND_AS = "Надіслати як"
    const val ANNOUNCE_EMAIL = "Електронний лист"
    const val ANNOUNCE_PUSH = "Push-сповіщення"
    const val ANNOUNCE_EMAIL_OFF = "На цьому сервері не налаштовано електронну пошту"
    const val ANNOUNCE_PUSH_OFF = "На цьому сервері не налаштовано push-сповіщення"
    const val ANNOUNCE_PUSH_CUT = "Push-сповіщення показують лише перші 300 символів повідомлення."
    const val ANNOUNCE_SEND = "Надіслати"
    const val ANNOUNCE_CONFIRM_TITLE = "Надіслати це оголошення?"
    const val ANNOUNCE_CLOSE = "Закрити"
    const val ANNOUNCE_CANCEL = "Скасувати"
    fun announceSubject(title: String, group: String) = "${title.trim()}: $group"
    fun announceCount(length: Int, max: Int) = "$length/$max"
    fun announceConfirm(group: String, email: Boolean, push: Boolean): String {
        val ways = listOfNotNull("електронним листом".takeIf { email }, "push-сповіщенням".takeIf { push }).joinToString(" і ")
        return "Учасники групи «$group» отримають це $ways. Скасувати надсилання буде неможливо."
    }
    fun announcePushSummary(reached: Int, notReached: Int): String {
        val total = reached + notReached
        if (notReached == 0) return if (reached == 1) "Push-сповіщення надіслано 1 учаснику." else "Push-сповіщення надіслано всім учасникам ($total)."
        val people = plural(total, "учасника", "учасників", "учасників")
        val off = plural(notReached, "учасника", "учасників", "учасників")
        return "Push-сповіщення отримали $reached з $total $people. У $notReached $off вимкнено сповіщення або немає пристрою."
    }
    const val DELIVERY_INCOMPLETE = "Вкажіть повне ім’я, електронну пошту, телефон і адресу, щоб подарунок міг до вас дійти."
    fun fieldRequired(label: String) = "Поле «$label» обов’язкове."
    fun fieldTooLong(label: String, max: Int) = "Поле «$label» може містити до $max ${plural(max, "символу", "символів", "символів")}."
    const val SAVE = "Зберегти"
    const val SAVING = "Збереження..."

    // --- letters from a receiver to their Santa ---
    const val SEND_LETTER = "Надіслати лист"
    const val INBOX = "Вхідні"
    const val OUTBOX = "Надіслані"
    const val TITLE_SEND_LETTER = "Листи вашому Санті"
    const val TITLE_INBOX = "Листи від вашого отримувача"
    fun lettersFrom(receiver: String?) = if (receiver == null) TITLE_INBOX else "Листи від $receiver"
    const val LETTER_SHEET_TITLE = "Написати лист"
    const val LETTER_TITLE_LABEL = "Заголовок"
    const val LETTER_TEXT_LABEL = "Текст"
    const val SEND = "Надіслати"
    const val SENDING = "Надсилання..."
    const val NO_LETTERS_SENT = "Ви ще не надіслали жодного листа."
    const val NO_LETTERS_RECEIVED = "Листів поки немає."
    const val LETTERS_CLOSED = "Листи більше не можна надсилати."
    fun letterLimit(max: Int) = "Ви вже надіслали максимальну кількість листів ($max)."
    fun letterSentAt(time: String) = "Надіслано $time"
    const val NOTICE_LETTERS_LOCKED = "Листи більше не можна надсилати. Екран оновлено."
    const val NOTICE_LETTERS_LIMIT = "Ви вже надіслали максимальну кількість листів, тому цей лист не надіслано."
    const val ADMIN_LETTERS_NONE = "Листів ще не надсилали."
    fun adminLettersTitle(receiver: String) = "Листи від $receiver"
    const val SAVED = "Збережено."

    // --- the announcements the owner has sent, read by the people of the group ---
    const val ANNOUNCEMENTS = "Оголошення"
    const val NO_ANNOUNCEMENTS = "Оголошень поки немає."
    const val ANNOUNCEMENT_TITLE_LABEL = "Заголовок"
    const val ANNOUNCEMENT_TEXT_LABEL = "Повідомлення"
    /** The name of the icon that closes a pane, for assistive technology. */
    fun closePane(title: String) = "Закрити: $title"
    fun announcementSentAt(time: String) = "Надіслано $time"

    /** What a screen reader hears of the announcements a person has not seen, for a group's entry and its sidebar line. */
    fun newAnnouncements(count: Int) = "$count ${plural(count, "нове оголошення", "нові оголошення", "нових оголошень")}"

    const val SECRET_SANTA_FOR = "Ви Таємний Санта для:"
    const val KEEP_IT_SECRET = "Тсс... Тримайте це в секреті!"
    const val TELL_YOUR_SANTA = "Розкажіть своєму Санті, чого ви хочете, і дайте йому краще вас пізнати!"
    const val YOUR_STUFF = "Ваші розділи:"
    const val DELIVERY_INFO = "Дані для доставки"
    const val DELIVERY_INFO_NEEDED = "Заповніть дані для доставки, щоб отримати свій таємний подарунок!"
    const val EDIT_DELIVERY_INFO = "Змінити дані для доставки"
    const val SEE_WISHLIST = "Переглянути список бажань"
    const val ASK_QUESTIONS = "Поставити запитання"
    const val EDIT_WISHLIST = "Редагувати список бажань"
    const val RESPOND_TO_SANTA = "Відповісти Санті"
    const val REVEAL_SANTA = "Дізнатися, хто ваш Санта"


    const val RECEIVER_NAME = "Ім’я"
    const val RECEIVER_EMAIL = "Електронна пошта"
    const val RECEIVER_ADDRESS = "Адреса"
    const val RECEIVER_PHONE = "Телефон"
    const val RECEIVER_DELIVERY = "Інформація для доставки"
    const val NO_POSTAL_DETAILS = "Ваш отримувач ще не вказав дані для доставки."
    const val ASK_QUESTION = "Поставити запитання"
    const val NO_QUESTIONS_ASKED = "Ви ще нічого не запитали."
    const val NOT_ANSWERED = "Ще без відповіді"
    const val UNANSWERED = "Без відповіді"
    const val READ_NEW = "Нове"
    const val READ_EDITED = "Змінено"
    const val ANSWER = "Відповідь"
    const val ANSWER_ACTION = "Відповісти"
    const val CHANGE_ANSWER = "Змінити відповідь"
    const val YOUR_ANSWER = "Ваша відповідь"
    const val YOUR_QUESTION = "Ваше запитання"
    const val THREAD_CLOSED = "Запитання та відповіді більше не можна змінювати."
    fun questionLimit(max: Int) = "Ви вже поставили максимальну кількість запитань ($max)."
    const val NOTICE_THREAD_LOCKED = "Запитання та відповіді більше не можна змінювати. Екран оновлено."
    const val NOTICE_LIMIT_REACHED = "Ви вже поставили максимальну кількість запитань, тому це запитання не надіслано."
    const val NOTICE_QUESTION_ANSWERED = "На це запитання вже відповіли, тому його не можна видалити. Екран оновлено."
    const val DELETE_QUESTION_TITLE = "Видалити це запитання?"
    fun deleteQuestionBody(number: Int, text: String) = "Запитання №$number «$text» буде видалено. Ваш отримувач більше його не побачить."
    fun deleteQuestionLabel(number: Int) = "Видалити запитання №$number"
    const val NOTICE_QUESTION_GONE = "Цього запитання більше не існує. Екран оновлено."
    const val NO_SANTA_QUESTIONS = "Ваш Санта ще нічого не запитав."
    const val SANTA_NOT_YET = "Ви дізнаєтеся, хто ваш Санта, коли групу буде заархівовано."
    const val SANTA_USERNAME = "Ім’я користувача"
    const val SANTA_FULL_NAME = "Ім’я"

    const val ADD_ITEM = "Додати бажання"
    const val OK = "OK"
    const val CANCEL = "Скасувати"
    const val CLOSE = "Закрити"
    const val NOTE_LABEL = "Примітка"
    const val QUESTION_LABEL = "Запитання"
    const val ITEM_LABEL = "Бажання"
    const val DESCRIPTION_LABEL = "Опис"
    const val TAB_WISHLIST = "Список бажань"
    const val TAB_QUESTIONS = "Запитання"
    const val TITLE_RECEIVING = "Подарунок від Таємного Санти"
    const val TITLE_YOUR_WISHLIST = "Ваш список бажань"
    const val TAB_YOUR_WISHLIST = "Ваш список бажань"
    const val TAB_RESPOND = "Відповіді Таємному Санті"
    const val COPY = "Копіювати"
    const val COPIED = "Скопійовано"
    const val COPY_ALL = "Копіювати все"
    const val COPY_FAILED = "Не вдалося скопіювати"
    const val OPEN_LINK_IN_BROWSER = "Відкрити посилання в браузері"
    const val DELETE = "Видалити"
    const val ADD_ITEM_TITLE = "Додати бажання"
    const val EDIT_ITEM_TITLE = "Редагувати бажання"
    const val FIELD_TITLE = "Назва"
    const val FIELD_NOTE = "Примітка (необов’язково)"
    const val FIELD_URL = "Посилання (необов’язково)"
    const val ADD_LINK = "Додати посилання"
    const val REMOVE_LINK = "Видалити посилання"
    fun linksCount(count: Int, max: Int) = "Посилань: $count з $max"
    fun linksAtMost(max: Int) = "Можна додати не більше ніж $max ${plural(max, "посилання", "посилання", "посилань")}."
    const val DELETE_ITEM_TITLE = "Видалити це бажання?"
    fun deleteItemBody(title: String) = "«$title» буде видалено з вашого списку."
    const val EDIT_ITEM = "Редагувати бажання"
    const val MOVE_UP = "Перемістити вгору"
    const val MOVE_DOWN = "Перемістити вниз"
    const val DRAG_TO_REORDER = "Перетягніть, щоб змінити порядок"
    const val WISHLIST_EMPTY = "Ви ще нічого не додали до цього списку."
    const val WISHLIST_CLOSED = "Цей список більше не можна змінювати."
    fun wishlistFull(max: Int) = "Ваш список заповнено ($max ${plural(max, "бажання", "бажання", "бажань")}). Видаліть одне, щоб додати інше."
    const val RECEIVER_WISHLIST_EMPTY = "Ваш отримувач ще нічого не додав."
    const val NOTICE_CHANGED_ELSEWHERE = "Ваш список змінили на іншому пристрої, тому його оновлено."
    const val NOTICE_ITEM_GONE = "Цього бажання більше не існує. Список оновлено."
    const val NOTICE_LOCKED = "Цей список більше не можна змінювати. Його оновлено."
    const val NOTICE_LIST_FULL = "Ваш список заповнено, тому бажання не додано."

    const val TRY_AGAIN = "Спробувати ще раз"

    const val LOCAL_NETWORK_TITLE = "Дозвольте доступ до локальної мережі"
    const val LOCAL_NETWORK_WHY = "Сервер розташований у приватній мережі (на цьому комп’ютері або у вашій домашній чи робочій мережі). Щоб застосунок міг до нього під’єднатися, Android потребує вашого дозволу."
    const val LOCAL_NETWORK_CONTINUE = "Продовжити"
    const val LOCAL_NETWORK_DENIED = "Без доступу до локальної мережі сервер недоступний."
    const val LOCAL_NETWORK_TRY_AGAIN = "Спробувати ще раз"
    const val LOCAL_NETWORK_SETTINGS_HINT = "Android більше не питатиме. Дозвольте цьому застосунку «Пристрої поблизу» або доступ до локальної мережі в його налаштуваннях."
    const val LOCAL_NETWORK_OPEN_SETTINGS = "Відкрити налаштування"

    const val TITLE_GROUPS = "Групи"
    const val TITLE_GROUP = "Група"
    const val TITLE_DELIVERY_INFO = "Дані для доставки"
    const val TITLE_SETTINGS = "Налаштування"
    const val SIDEBAR_OVERVIEW = "Огляд"
    const val SIDEBAR_GIVING = "Я дарую"
    const val SIDEBAR_RECEIVING = "Мені дарують"
    const val TITLE_ADMIN = "Адміністрування"
    const val ADMIN_NO_GROUPS = "У вас ще немає жодної групи. Створіть її кнопкою +."
    const val NEW_GROUP = "Нова група"
    const val GROUP_NAME = "Назва"
    const val TBD = "Уточнюється"
    const val WHEN_LABEL = "Коли?"
    const val WHERE_LABEL = "Де?"
    const val BUDGET_LABEL = "Бюджет?"
    const val GROUP_DESCRIPTION = "Опис (необов’язково)"
    const val GROUP_LOCATION = "Місце (необов’язково)"
    const val GROUP_BUDGET = "Бюджет (необов’язково)"
    const val GROUP_CURRENCY = "Валюта"
    const val GROUP_DATE = "Дата (необов’язково)"
    const val GROUP_TIME = "Час (необов’язково)"
    const val PICK_DATE = "Виберіть дату"
    const val PICK_TIME = "Виберіть час"
    const val CLEAR_FIELD = "Очистити"
    const val ADMIN_EDIT_DETAILS = "Змінити деталі"
    const val ADMIN_EDIT_PARTICIPANTS = "Змінити учасників"
    const val ADMIN_PARTICIPANTS_TITLE = "Учасники"
    const val ADMIN_USERNAME = "Ім’я користувача"
    const val ADMIN_ADD = "Додати"
    const val ADMIN_REMOVE = "Вилучити"
    const val ADMIN_MARK_NO_ACCOUNT = "немає облікового запису"
    const val ADMIN_MARK_TEMPORARY = "тимчасовий пароль"
    const val ADMIN_MARK_INCOMPLETE = "неповні дані для доставки"
    const val ADMIN_LEGEND_NO_ACCOUNT = "* немає облікового запису"
    const val ADMIN_GIVES_TO = "дарує"
    fun onTemporaryPassword(count: Int) = "$count з тимчасовим паролем"
    fun withIncompleteInfo(count: Int) = "$count з неповними даними для доставки"
    const val ADMIN_NO_PARTICIPANTS = "Ще нікого не додано."
    const val ADMIN_STATE_DRAFT = "Чернетка"
    const val ADMIN_NOTE_DRAFT = "Група готується. Учасники її ще не бачать."
    const val ADMIN_NOTE_PENDING = "Усі зі списку мають облікові записи й бачать групу. Людей ще можна додавати або вилучати."
    const val ADMIN_NOTE_ACTIVE = "Жеребкування проведено. Склад учасників більше не можна змінити."
    const val ADMIN_NOTE_ARCHIVED = "Цей обмін подарунками завершено."
    const val STEP_MAKE_PENDING = "Відкрити групу"
    const val STEP_DRAW = "Провести жеребкування"
    const val STEP_ARCHIVE = "Архівувати"
    const val STEP_MAKE_PENDING_BODY = "Після цього всі зі списку побачать групу. Для кожного, хто ще не має облікового запису, буде створено запис із тимчасовим паролем."
    const val STEP_DRAW_BODY = "Жеребкування буде проведено зараз, і склад учасників більше не можна буде змінити."
    const val STEP_ARCHIVE_BODY = "Обмін подарунками завершиться. Група стане доступною лише для перегляду."
    const val DUPLICATE = "Дублювати"
    const val DUPLICATE_TITLE = "Дублювати цю групу?"
    const val DUPLICATING = "Дублювання..."
    fun duplicateBody(copyName: String) = "Буде створено нову чернетку «$copyName» з тими самими деталями й учасниками."
    const val STEP_DELETE_TITLE = "Видалити цю групу?"
    const val DELETE_IMPACT_TITLE = "Видалити цю групу з усім її вмістом?"
    const val DELETE_IMPACT_FOREVER = "Цю дію не можна скасувати."
    const val DELETE_EVERYTHING = "Видалити все"

    /** "12 wishlist items, 7 questions, 5 answers and the draw": only what there is, with the right plural. */
    fun deleteImpactBody(wishlistItems: Int, questions: Int, answers: Int, draw: Boolean): String {
        val parts = buildList {
            if (wishlistItems > 0) add("$wishlistItems ${plural(wishlistItems, "бажання", "бажання", "бажань")} зі списків")
            if (questions > 0) add("$questions ${plural(questions, "запитання", "запитання", "запитань")}")
            if (answers > 0) add("$answers ${plural(answers, "відповідь", "відповіді", "відповідей")}")
            if (draw) add("результати жеребкування")
        }
        val list = when (parts.size) {
            0 -> "усе, що в ній є"
            1 -> parts.single()
            else -> parts.dropLast(1).joinToString(", ") + " і " + parts.last()
        }
        return "Також буде видалено $list."
    }
    fun stepDeleteBody(name: String) = "«$name» буде видалено. Цю дію не можна скасувати."
    fun stepTitle(label: String) = "$label?"
    fun drawNeedsPeople(min: Int) = "Для жеребкування потрібно щонайменше $min ${plural(min, "учасник", "учасники", "учасників")}."
    const val NOTICE_GROUP_CHANGED = "Група змінилася, тому її оновлено."
    const val NOTICE_ROSTER_FROZEN = "Склад учасників більше не можна змінити. Групу оновлено."
    const val PASSWORDS_TITLE = "Тимчасові паролі"
    const val GET_PASSWORDS = "Отримати паролі"
    const val PASSWORDS_ASKED_FOR_BODY = "Ці люди ще не змінили пароль. Передайте кожному його пароль. Під час першого входу його потрібно буде змінити."
    const val PASSWORDS_NOBODY = "У цій групі ні в кого немає тимчасового пароля."
    const val PASSWORDS_BODY = "Передайте кожному його пароль. Під час першого входу його потрібно буде змінити. Доти ви можете знову переглянути пароль у розділі «Користувачі»."
    const val HANDOVER_BUTTON = "Передати адміністрування"
    const val HANDOVER_TITLE = "Передати адміністрування?"
    fun handOverBody(username: String) =
        "$username стане адміністратором, а ви перестанете ним бути. Усі ваші групи та всі створені вами облікові записи належатимуть $username, і лише $username зможе повернути вам цю роль."
    const val HANDOVER_PASSWORD = "Ваш пароль"
    const val HANDOVER_CONFIRM = "Передати"
    fun handOverBlocked(username: String) = "Щоб отримати роль адміністратора, $username має спершу змінити свій тимчасовий пароль."
    fun handedOverNotice(username: String) = "$username тепер адміністратор. Ви можете й далі користуватися застосунком як учасник."
    const val NOTICE_HANDOVER_REFUSED = "Ця людина зараз не може отримати роль адміністратора. Оновіть сторінку та спробуйте ще раз."
    fun handOverPaused(minutes: Int?) =
        if (minutes == null) "Забагато спроб. Спробуйте пізніше."
        else "Забагато спроб. Спробуйте ще раз приблизно через $minutes ${plural(minutes, "хвилину", "хвилини", "хвилин")}."
    const val RESET_PASSWORD = "Скинути пароль"
    const val RESET_TITLE = "Скинути пароль?"
    fun resetBody(username: String) = "Старий пароль і всі активні сеанси $username перестануть діяти. Буде створено новий тимчасовий пароль, який потрібно буде змінити під час наступного входу."
    const val RESET_DONE_TITLE = "Новий тимчасовий пароль"
    const val RESET_DONE_BODY = "Передайте його цій людині. Під час наступного входу пароль потрібно буде змінити."
    const val USER_TEMPORARY_PASSWORD = "Тимчасовий пароль"
    const val USER_MUST_CHANGE = "має змінити пароль"
    const val USER_MUST_CHANGE_NOTE = "Пароль ще не змінено. Це потрібно зробити під час першого входу."
    const val USER_FIELD_NAME = "Повне ім’я"
    const val USER_FIELD_EMAIL = "Електронна пошта"
    const val NOTICE_RESET_FAILED = "Не вдалося скинути пароль. Спробуйте ще раз."
    const val USER_NO_PROFILE = "Ця людина ще не додала жодних даних."
    const val USER_GONE = "Цей користувач більше недоступний."
    const val ADMIN_SEARCH_USERS = "Пошук користувачів"
    const val USERS_NO_MATCH = "Жоден користувач не відповідає запиту."
    const val USER_NOT_IN_GROUP = "Не входить до жодної групи"
    const val USER_DELETE = "Видалити користувача"
    const val USER_DELETE_TITLE = "Видалити цього користувача?"
    fun deleteUserBody(username: String) =
        "$username не входить до жодної групи. Обліковий запис не можна буде відновити; його пристрої та налаштування сповіщень також буде видалено."
    const val NOTICE_DELETE_FAILED = "Не вдалося видалити користувача. Спробуйте ще раз."
    const val NOTICE_DELETE_REFUSED = "Цього користувача вже не можна видалити: тепер він входить до групи."
    /** The label above the pairs, with how many people the draw is for: "Who gives to whom (4 participants)". */
    fun adminDraw(participants: Int) = "Хто кому дарує (${participantCount(participants)})"
    const val ADMIN_DRAW_FAILED = "Не вдалося завантажити результати жеребкування."
    const val ADMIN_SHEET_CLOSE = "Закрити"

    // --- draw rules
    const val RULES_BUTTON = "Правила жеребкування"
    const val RULES_TITLE = "Правила жеребкування"
    const val RULES_NONE = "Правил ще немає. Правила задають або забороняють, хто кому дарує під час жеребкування."
    const val RULES_ADD_TITLE = "Додати правило"
    const val RULES_GIVER = "Дарувальник"
    const val RULES_RECEIVER = "Отримувач"
    const val RULES_MUST = "Обов’язково дарує"
    const val RULES_NEVER = "Ніколи не дарує"
    const val RULES_BOTH_WAYS = "В обидва боки"
    const val RULES_DELETE = "Видалити правило"
    const val RULES_FIXED = "Жеребкування вже проведено, тому ці правила зафіксовано."
    const val RULES_FEW_DRAWS = "Ці правила залишають дуже мало можливих варіантів жеребкування. Той, хто їх знає, може здогадатися, хто кому дарує."
    const val RULES_OWNER_TAKES_PART = "Ви берете участь у цій групі, тож правила частково розкривають вам результат жеребкування."
    const val RULES_OPEN = "Відкрити правила"
    const val RULES_GONE = "Ці правила більше недоступні."
    fun ruleSentence(giver: String, receiver: String, must: Boolean) =
        if (must) "$giver обов’язково дарує $receiver" else "$giver ніколи не дарує $receiver"
    fun rulesDeletedNotice(rules: List<String>) =
        "Ці правила видалено, бо хтось вийшов із групи: ${rules.joinToString("; ")}."
    const val ADMIN_QUESTIONS_TITLE = "Запитання"
    const val ADMIN_YOU = "ви"
    fun adminPair(santa: String, receiver: String) = "$santa $ADMIN_GIVES_TO $receiver"
    const val ADMIN_OPEN_WISHLIST = "Переглянути список бажань"
    fun adminWishlistTitle(username: String) = "Список бажань $username"
    const val ADMIN_WISHLIST_EMPTY = "Ця людина ще нічого не додала."
    const val ADMIN_DELIVERY_EMPTY = "Ця людина ще не додала даних для доставки."
    fun missingFields(names: List<String>) = "Бракує: ${names.joinToString(", ")}"
    const val ADMIN_THREAD_EMPTY = "Запитань ще не було."
    fun added(time: String) = "Додано $time"
    fun changed(time: String) = "Змінено $time"
    /** What a screen reader says for a button or tab that carries a count of unanswered questions. */
    fun withUnanswered(name: String, count: Int) = "$name, без відповіді: $count"

    /** What a screen reader says for a button that carries a count of things that are new to the Santa. */
    fun withNew(name: String, count: Int) = "$name, нових: $count"

    fun withNewOrEdited(name: String, count: Int) = "$name, нових або змінених: $count"
    fun asked(time: String) = "Запитано $time"
    fun answered(time: String) = "Відповідь надано $time"
    fun answerChanged(time: String) = "Відповідь змінено $time"
    const val ADMIN_PARTICIPANT_GONE = "Ця людина більше недоступна."
    const val ADMIN_NOT_READABLE = "Зараз група в стані, коли це неможливо переглянути."
    const val ADMIN_ALREADY_LISTED = "Це ім’я користувача вже є у списку."
    const val GROUP_CLOSED_FOR_EDITS = "Цю групу більше не можна редагувати."
    const val ADMIN_TAB_GROUPS = "Групи"
    const val ADMIN_TAB_USERS = "Користувачі"
    const val ADMIN_USER = "Користувач"
    const val ADMIN_GROUPS = "Групи"
    const val ADMIN_NEW_GROUP = "Нова група"
    const val ADMIN_GROUP = "Група"
    const val ADMIN_EDIT_GROUP = "Редагувати групу"
    const val BACK = "Назад"
    const val SWITCH_TO_ADMIN = "Перейти в режим адміністратора"
    const val SWITCH_TO_PARTICIPANT = "Перейти в режим учасника"

    const val PARTICIPANT_VIEW = "Учасник"
    const val ADMIN_VIEW = "Адміністратор"

    fun signedInAs(username: String) = "Ви увійшли як $username"
    fun currentView(view: String) = "Режим: $view"
    const val PARTICIPANT_PLACEHOLDER = "Тут з’являться ваші групи, список бажань і запитання."
    const val ADMIN_PLACEHOLDER = "Тут з’явиться керування групами."
}
