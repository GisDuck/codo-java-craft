# Занятие 03. Собственный враждебный моб

**Продолжительность:** 120 минут  
**Возраст:** 12–14 лет  
**Среда:** Minecraft 1.20.1 · Forge 47.2.0 · Java 17

## Результат занятия

В моде появится отдельный тип зомби с собственной текстурой, характеристиками, яйцом призыва и таблицей добычи. Обычный зомби Minecraft останется без изменений.

## План занятия

| Время | Этап |
|---|---|
| 0–15 мин | Завершаем предметы и рецепт с прошлого занятия |
| 15–35 мин | Создаём Java-класс моба |
| 35–55 мин | Регистрируем сущность и яйцо призыва |
| 55–65 мин | Перерыв |
| 65–85 мин | Рисуем и подключаем текстуру |
| 85–100 мин | Настраиваем добычу через JSON |
| 100–115 мин | Преподаватель запускает игру, тестируем моба |
| 115–120 мин | Дополнительные задания и итоги |

## Подготовка преподавателя

Откройте Starter третьего занятия или проект ученика после занятия 02. В Materials находятся UV-заготовка, готовая текстура и примеры JSON. Сборку Gradle и запуск `runClient` выполняет преподаватель. Ученики редактируют Java и ресурсы, сохраняют файлы и сообщают о готовности к запуску.

Мы создаём отдельную сущность, а не заменяем стандартного зомби. Новый класс наследуется от `Zombie`, поэтому получает готовое поведение преследования и атаки.

## 1. Создаём класс моба · 15–25 минут

В `src/main/java/school` создайте Java Class с именем `CodoZombie`.

**CodoZombie.java**

```java
package school;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.Level;

public class CodoZombie extends Zombie {
    public CodoZombie(EntityType<? extends Zombie> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createCodoAttributes() {
        return Zombie.createAttributes()
            .add(Attributes.MAX_HEALTH, 30.0D)
            .add(Attributes.ATTACK_DAMAGE, 5.0D)
            .add(Attributes.MOVEMENT_SPEED, 0.27D);
    }
}
```

Разберите три части:

- `extends Zombie` — новый класс наследуется от стандартного зомби;
- `super(type, level)` — передаёт параметры родительскому конструктору;
- `createCodoAttributes()` — задаёт характеристики нового моба.

Вопрос группе: если изменить здоровье с 30 на 40, изменится ли текстура? Нет. Характеристики задаются Java-кодом, внешний вид — отдельным PNG-файлом.

## 2. Регистрируем новый тип сущности · 25–35 минут

Откройте `SchoolMod.java`. Существующие блоки, предметы и рецепты не удаляйте. Добавьте импорты:

```java
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
```

Объявите поля внутри класса, но вне конструктора:

```java
private static final DeferredRegister<EntityType<?>> entities =
    DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, "codomod");

public static final RegistryObject<EntityType<CodoZombie>> CODO_ZOMBIE =
    entities.register("codo_zombie", () ->
        EntityType.Builder.<CodoZombie>of(
            CodoZombie::new, MobCategory.MONSTER)
            .sized(0.6F, 1.95F)
            .clientTrackingRange(8)
            .build("codomod:codo_zombie"));
```

`MONSTER` помещает сущность в категорию враждебных мобов. `sized` задаёт ширину и высоту хитбокса. `clientTrackingRange` задаёт дистанцию, на которой клиент получает обновления сущности. Этот урок не добавляет естественное появление моба в мире.

Внутри конструктора рядом с регистрацией остальных реестров добавьте:

```java
entities.register(bus);
bus.addListener(this::registerAttributes);
```

Ниже конструктора, но внутри класса, создайте метод:

```java
private void registerAttributes(EntityAttributeCreationEvent event) {
    event.put(CODO_ZOMBIE.get(),
        CodoZombie.createCodoAttributes().build());
}
```

Метод передаёт Minecraft набор характеристик нового типа моба.

## 3. Добавляем яйцо призыва · 35–55 минут

В конструкторе `SchoolMod` зарегистрируйте яйцо после остальных предметов и до подключения шины событий:

```java
RegistryObject<Item> codoZombieSpawnEgg = items.register(
    "codo_zombie_spawn_egg", () -> new ForgeSpawnEggItem(
        CODO_ZOMBIE, 0x244B50, 0xD7A4FF, new Item.Properties()));
```

Два шестнадцатеричных значения задают основные цвета яйца. Предложите ученикам подобрать собственную пару цветов.

Добавьте в существующий обработчик вкладок:

```java
if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
    event.accept(codoZombieSpawnEgg.get());
}
```

Создайте `src/main/resources/assets/codomod/models/item/codo_zombie_spawn_egg.json`:

```json
{
  "parent": "minecraft:item/template_spawn_egg"
}
```

В `ru_ru.json` и `en_us.json` добавьте ключи `entity.codomod.codo_zombie` и `item.codomod.codo_zombie_spawn_egg`. Не удаляйте существующие записи. Проверьте запятые и точное написание ключей.

## 4. Создаём текстуру · 65–75 минут

Откройте Piskel и импортируйте `Materials/zombie_uv_template.png`. Это UV-развёртка: отдельные области изображения соответствуют поверхностям головы, туловища, рук и ног. Поэтому рисунок не выглядит как обычный портрет спереди.

Предложите ученикам изменить лицо, добавить маску или шлем, нарисовать одежду и символ на груди. Цветные области не перемещать, размер холста оставить 64 × 64 пикселя.

Экспортируйте PNG в масштабе 1× по пути:

`src/main/resources/assets/codomod/textures/entity/codo_zombie.png`

Если ученик не успевает закончить рисунок, можно использовать готовый `codo_zombie.png` из Materials.

## 5. Подключаем текстуру · 75–85 минут

Создайте `CodoZombieRenderer.java`. Он использует стандартный рендерер зомби, но указывает ему другую текстуру.

```java
package school;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.monster.Zombie;

public class CodoZombieRenderer extends ZombieRenderer {
    private static final ResourceLocation TEXTURE =
        new ResourceLocation("codomod", "textures/entity/codo_zombie.png");

    public CodoZombieRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(Zombie zombie) {
        return TEXTURE;
    }
}
```

Создайте `ClientModEvents.java`. Этот класс регистрирует рендерер на клиентской стороне.

```java
package school;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "codomod",
    bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void registerRenderers(
            EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(
            SchoolMod.CODO_ZOMBIE.get(), CodoZombieRenderer::new);
    }
}
```

## 6. Настраиваем добычу · 85–100 минут

Таблица добычи определяет, какие предметы выпадают после смерти сущности. Создайте папку:

`src/main/resources/data/codomod/loot_tables/entities/`

В ней создайте `codo_zombie.json`:

```json
{
  "type": "minecraft:entity",
  "pools": [
    {
      "rolls": 1,
      "conditions": [
        {
          "condition": "minecraft:killed_by_player"
        }
      ],
      "entries": [
        {
          "type": "minecraft:item",
          "name": "minecraft:golden_apple"
        }
      ]
    }
  ]
}
```

Здесь одна попытка выпадения. Условие `killed_by_player` означает, что награда выдаётся, если моба убил игрок. В качестве награды указано золотое яблоко. Таблица относится только к `codo_zombie` и не меняет добычу обычных зомби.

**Мини-эксперимент:** замените `minecraft:golden_apple` на `minecraft:emerald`. Обсудите, какой ID предмета Minecraft нужно указать для другой награды.

## 7. Проверяем моба · 100–115 минут

Ученики сохраняют файлы и сообщают о готовности. Преподаватель запускает `runClient`.

Для проверки можно использовать яйцо призыва или команды:

```text
/difficulty normal
/time set night
/give @s codomod:codo_zombie_spawn_egg
/give @s codomod:ruby_sword
/gamemode survival
```

Проверьте, что новый моб отличается внешним видом, преследует игрока и наносит урон. Убейте его самостоятельно: команда `/kill` не подходит для проверки условия `killed_by_player`. После убийства должно выпасть золотое яблоко.

## Дополнительные задания

### 1. Быстрый и сильный моб

Предложите изменить баланс характеристик: здоровье, урон или скорость. После каждого изменения ученик объясняет, как оно повлияет на сложность боя.

```java
.add(Attributes.MAX_HEALTH, 40.0D)
.add(Attributes.ATTACK_DAMAGE, 7.0D)
.add(Attributes.MOVEMENT_SPEED, 0.34D)
```

### 2. Редкая награда

Измените таблицу добычи так, чтобы награда выпадала не всегда. Добавьте условие случайного шанса и обсудите, почему несколько убийств подряд могут не дать предмет.

```json
{
  "condition": "minecraft:random_chance_with_looting",
  "chance": 0.25,
  "looting_multiplier": 0.1
}
```

### 3. Несколько видов добычи

Добавьте второй предмет в таблицу добычи. Например, пусть моб всегда оставляет обычный предмет, а золотое яблоко выпадает с небольшим шансом. Ученик самостоятельно разбирается, где начинается новый pool или entry, и проверяет корректность JSON.

### 4. Собственный дизайн

Перерисуйте текстуру: придумайте мобу тему, лицо, одежду и знак на груди. Подберите цвета яйца призыва. Название меняйте только в языковых файлах, не переименовывая технические ID.

## Если что-то не работает

- **Моб не появляется:** проверьте регистрацию `entities`, вызов `entities.register(bus)` и регистрацию атрибутов.
- **Текстура чёрно-фиолетовая:** проверьте путь и имя `codo_zombie.png`, а также регистрацию рендерера.
- **Яйца нет в творческом инвентаре:** проверьте регистрацию предмета и вкладку `SPAWN_EGGS`.
- **Название отображается как ключ:** проверьте `ru_ru.json`, `en_us.json`, запятые и написание ключей.
- **Награда не выпадает:** проверьте путь `loot_tables/entities`, имя файла и то, что моб убит игроком.

## Итог занятия

У ученика есть отдельный враждебный моб с собственными характеристиками, текстурой и яйцом призыва. Его добыча задаётся отдельным JSON-файлом. Java описывает сущность и параметры, PNG отвечает за внешний вид, JSON задаёт правила выпадения предметов.
