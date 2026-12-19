# Занятие 02. Инструменты и магическая еда

**Продолжительность:** 120 минут  
**Возраст:** 12–14 лет  
**Формат:** продолжение проекта первого занятия

## Результат занятия

В моде появятся три предмета: меч, кирка и магическое яблоко. Ученики нарисуют текстуры, зарегистрируют предметы в Java, добавят их в творческий инвентарь и создадут рецепты крафта. Яблоко будет давать эффект скорости.

> Важно: ученики продолжают проект первого занятия. Новый проект создавать не нужно. Сборку Gradle и запуск игры выполняет преподаватель.

## План занятия

| Время | Этап |
|---|---|
| 0–10 мин | Открываем проект первого занятия |
| 10–30 мин | Рисуем три спрайта в Piskel |
| 30–55 мин | Добавляем меч и кирку |
| 55–65 мин | Перерыв |
| 65–80 мин | Создаём модели, переводы и вкладки креатива |
| 80–95 мин | Добавляем JSON-рецепты |
| 95–110 мин | Создаём магическое яблоко |
| 110–120 мин | Проверка и дополнительные задания |

## Подготовка преподавателя

Откройте Starter или проект ученика после первого занятия. В Materials находятся готовые рисунки и JSON-примеры. Сохраните индивидуальные переводы учеников.

В коде остаются технические ID первого занятия: `ruby_ore`, `raw_ruby`, `ruby_sword`, `ruby_pickaxe`, `ruby_apple`. На экране предметы называются Кода. Не переименовывайте технические ID: названия можно менять в языковых JSON-файлах.

## 1. Рисуем предметы · 10–30 минут

Откройте Piskel: **Create Sprite → Resize → 16 × 16**. Используйте прозрачный фон и один кадр.

- **Меч:** диагональное лезвие, тёмный контур, блики и рукоять.
- **Кирка:** рукоять и широкая головка. Цвет материала должен сочетаться с мечом.
- **Яблоко:** силуэт, тень, блик и листок.

Экспортируйте PNG в масштабе 1× в папку:

`src/main/resources/assets/codomod/textures/item/`

Файлы: `ruby_sword.png`, `ruby_pickaxe.png`, `ruby_apple.png`.

Если ученик не успевает, используйте материалы из `Materials/Sprites`. Текстуру руды не меняем.

**Объяснение:** PNG отвечает за внешний вид предмета. Поведение задаётся Java-классом, а способ получения — JSON-рецептом.

## 2. Добавляем меч и кирку · 30–55 минут

Откройте `src/main/java/school/SchoolMod.java`. Добавьте импорты:

```java
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
```

Регистрации размещаются внутри конструктора после `rawRuby` и до подключения `IEventBus bus`.

**Меч:**

```java
RegistryObject<Item> rubySword = items.register("ruby_sword", () -> {
    Item.Properties properties = new Item.Properties();
    return new SwordItem(Tiers.IRON, 5, -2.4F, properties);
});
```

Число `5` — добавка к урону, `-2.4F` — модификатор скорости атаки. При базе железного меча получается 8 единиц урона.

**Кирка — сначала предложите ученикам написать самостоятельно:**

```java
RegistryObject<Item> rubyPickaxe = items.register("ruby_pickaxe", () -> {
    Item.Properties properties = new Item.Properties();
    return new PickaxeItem(Tiers.DIAMOND, 1, -2.8F, properties);
});
```

`Tiers.DIAMOND` задаёт материал инструмента. Последние два числовых параметра относятся к атаке, а не к скорости добычи.

**Мини-эксперимент:** измените значение урона меча с 5 на 8. Обсудите, как поменяется результат удара.

## 3. Модели и вкладки · 65–80 минут

Создайте модели в `src/main/resources/assets/codomod/models/item/`. Имя JSON-файла должно совпадать с ID предмета.

**ruby_sword.json и ruby_pickaxe.json:**

```json
{
  "parent": "minecraft:item/handheld",
  "textures": {
    "layer0": "codomod:item/ruby_sword"
  }
}
```

Для кирки замените `ruby_sword` на `ruby_pickaxe`.

**ruby_apple.json:**

```json
{
  "parent": "minecraft:item/generated",
  "textures": {
    "layer0": "codomod:item/ruby_apple"
  }
}
```

`handheld` используется для предметов, которые держат как инструмент. `generated` — для обычных предметов.

Добавьте в существующий обработчик `bus.addListener`, не удаляя старые условия:

```java
if (event.getTabKey() == CreativeModeTabs.COMBAT) {
    event.accept(rubySword.get());
}
if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
    event.accept(rubyPickaxe.get());
}
```

## 4. Переводы и рецепты · 80–95 минут

В `assets/codomod/lang/ru_ru.json` добавьте названия предметов. Аналогичные ключи добавьте в `en_us.json`. Существующие записи не удаляйте.

Пример русских названий:

```json
{
  "item.codomod.ruby_sword": "Меч Кода",
  "item.codomod.ruby_pickaxe": "Кирка Кода",
  "item.codomod.ruby_apple": "Яблоко Кода"
}
```

Создайте рецепты в `src/main/resources/data/codomod/recipes/`.

**ruby_sword.json:**

```json
{
  "type": "minecraft:crafting_shaped",
  "pattern": [" R ", " R ", " S "],
  "key": {
    "R": {"item": "codomod:raw_ruby"},
    "S": {"item": "minecraft:stick"}
  },
  "result": {"item": "codomod:ruby_sword", "count": 1}
}
```

**ruby_pickaxe.json:**

```json
{
  "type": "minecraft:crafting_shaped",
  "pattern": ["RRR", " S ", " S "],
  "key": {
    "R": {"item": "codomod:raw_ruby"},
    "S": {"item": "minecraft:stick"}
  },
  "result": {"item": "codomod:ruby_pickaxe", "count": 1}
}
```

Попросите учеников объяснить, что означает каждая строка `pattern`. Пробел — пустая ячейка верстака.

## 5. Магическое яблоко · 95–110 минут

Добавьте импорты:

```java
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
```

Внутри конструктора зарегистрируйте яблоко:

```java
RegistryObject<Item> rubyApple = items.register("ruby_apple", () -> {
    FoodProperties food = new FoodProperties.Builder()
        .nutrition(6)
        .saturationMod(0.8F)
        .alwaysEat()
        .effect(() -> new MobEffectInstance(
            MobEffects.MOVEMENT_SPEED, 200, 1), 1.0F)
        .build();

    Item.Properties properties = new Item.Properties().food(food);
    return new Item(properties);
});
```

Разберите параметры:

- `nutrition(6)` — восстановление голода;
- `200` тиков — 10 секунд;
- `1` — второй уровень эффекта;
- `1.0F` — вероятность эффекта 100%;
- `alwaysEat()` — яблоко можно съесть даже при полном голоде.

Добавьте предмет в творческий инвентарь:

```java
if (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
    event.accept(rubyApple.get());
}
```

**ruby_apple.json:**

```json
{
  "type": "minecraft:crafting_shaped",
  "pattern": [" R ", "RAR", " R "],
  "key": {
    "R": {"item": "codomod:raw_ruby"},
    "A": {"item": "minecraft:apple"}
  },
  "result": {"item": "codomod:ruby_apple", "count": 1}
}
```

## 6. Демонстрация · 110–120 минут

Ученики сохраняют файлы и сообщают о готовности. Преподаватель запускает `runClient`.

Для быстрой проверки можно выдать предметы командами:

```text
/give @s codomod:raw_ruby 32
/give @s minecraft:stick 16
/give @s minecraft:apple 8
/gamemode survival
```

На верстаке соберите три рецепта. Проверьте предметы в творческом инвентаре. Съешьте яблоко и посмотрите на эффект скорости.

## Дополнительные задания

### 1. Новый топор

Нарисуйте PNG 16 × 16, зарегистрируйте предмет, добавьте модель, перевод, вкладку и рецепт. Используйте три единицы Raw Codo и две палки.

Подсказка:

```java
import net.minecraft.world.item.AxeItem;

new AxeItem(Tiers.IRON, 6.0F, -3.1F, properties)
```

### 2. Легендарный меч

Измените характеристики меча и добавьте редкость:

```java
new Item.Properties().rarity(Rarity.EPIC)
```

### 3. Яблоко с риском

Добавьте эффекты с независимой вероятностью: сила — 50%, отравление — 30%.

```java
.effect(() -> new MobEffectInstance(
    MobEffects.DAMAGE_BOOST, 200, 0), 0.5F)
.effect(() -> new MobEffectInstance(
    MobEffects.POISON, 100, 0), 0.3F)
```

### 4. Секретный рецепт

Измените `pattern` и ингредиенты. Предложите соседу найти комбинацию на верстаке.

## Пояснения преподавателю

**Регистрация предмета.** Вызов `items.register` связывает ID предмета с Java-объектом. Для меча и кирки используются разные классы, потому что у них разное встроенное поведение.

**Наследование.** Мы не пишем заново механику оружия и инструментов. `SwordItem` и `PickaxeItem` уже реализуют базовое поведение, а параметры конструктора задают особенности экземпляра.

**FoodProperties.Builder.** Это объект настройки еды. Вызовы `nutrition`, `saturationMod`, `alwaysEat` и `effect` последовательно добавляют свойства. `build()` завершает настройку.

**JSON-рецепт.** Java регистрирует предмет, а JSON описывает рецепт верстака. `pattern` задаёт расположение, `key` связывает символы с ингредиентами, `result` задаёт результат.

## Если что-то не работает

- Предмет не появился: проверьте регистрацию в нужной вкладке.
- Текстура отсутствует: проверьте имя PNG и путь в модели.
- Рецепт не работает: проверьте ID ингредиентов, кавычки и запятые.
- Не появляется эффект: проверьте регистрацию еды и параметры `MobEffectInstance`.
