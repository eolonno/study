import spacy
from spacy.lang.en.examples import sentences
from spacy import displacy

############################################################################
############ Английский ####################################################
############################################################################
# Загрузка английской NLP-модели
# загружает конвейер, используя имя установленного пакета, строковый путь или объект типа Path.
# spaCy попытается разрешить аргумент загрузки в следующием порядке:
# 1. Если конвейер загружается из строкового имени, spaCy предположит, что это пакет Python,
# импортирует его и вызовет собственный метод load () пакета.
# 2. Если конвейер загружается из пути, spaCy предположит, что это каталог данных, загрузит его config.cfg
# и будет использовать информацию о языке и конвейере для создания класса Language.
# Данные будут загружены через Language.from_disk.

nlp = spacy.load(name="en_core_web_sm"
                 # name     - пайплайн для загрузки, так называемое имя пакета или путь. Union[str, Path]
                 # KEYWORD-ONLY
                 # vocab    - опциональный разделяемый словарь подаваемый во время инициализации. Если true(начальное значение), новый объект словаря будет создан. Union[Vocab, bool]
                 # disable  - имена отключаемых компонентов. Отключенные элементы будут загружены, но не запустятся, пока не будут явно включены с помощью вызова nlp.enable_pipe. List[str]
                 # exclude  - имена исключаемых компонентов. Исключённые компоненты не загружаются. List[str]
                 # config   - необязательные переопределения конфигурации в виде вложенного словаря или словарь с ключом по значению раздела в точечной нотации, например "components.name.value". Union[Dict[str, Any], Config]
                 # RETURNS  - объект Language с загруженным конвейером. Language
                 )

# Текст для анализа
text = "London is the capital and most populous city of England and the United Kingdom."

# Парсинг текста с помощью spaCy. Эта команда запускает целый конвейер
doc = nlp(text)

print(doc.text)

# текст токена, начальная форма, часть речи, является ли стоп-словом
for token in doc:
    print(token.text, token.lemma_, token.pos_, token.is_stop)

# Построение дерева зависимостей
# (текст токена, тип зависимости(согласно Universal Dependency), корневое слово)

for token in doc:
    print(token.text, token.dep_, token.head)

# визуализации дерева зависимостей, а также распознанных сущностей
from spacy import displacy

displacy.render(docs=doc,  # Документ(ы) или диапазон(ы) для визуализации.
                style='dep',  # Стиль визуализации, "dep" or "ent". По умолчанию "dep".
                page=True,  # Отображать разметку как полную HTML-страницу. По умолчанию True.
                minify=False,  # Уменьшить разметку HTML. По умолчанию False.
                # options =       # Аргумент options позволяет указать дополнительные настройки для каждого визуализатора.
                manual=False,
                # Не разбирать документ, а ожидать словарный запас или список его слов. По умолчанию False.
                jupyter=True
                # Явно включить или отключить «режим Jupyter», чтобы вернуть разметку, готовую для отображения в Juputer Notebook. False (по умолчанию).
                )

# для расшифровки названий тегов можно воспользоваться функций explain:
print(spacy.explain("AUX"))
print(spacy.explain("CCONJ"))

doc2 = nlp("BBC correspondent Stive Bob has visited the Ukraine in 2021.")

for ent in doc2.ents:
    print(ent.text, ent.label_)
displacy.render(doc2, style='ent', jupyter=True)

print(spacy.explain("GPE"))

displacy.render(doc2[:], style='dep', jupyter=True)  # первые 10 doc[:10]

############################################################################
############ Русский #######################################################
############################################################################
import spacy
from spacy.lang.en.examples import sentences

# Загрузка русской NLP-модели
nlp = spacy.load("ru_core_news_sm")

# Текст для анализа
text = "Меня зовут Иван. Сейчас я учусь в универститете и живу в Минске."

# Парсинг текста с помощью spaCy. Эта команда запускает целый конвейер
doc = nlp(text)

print(doc.text)

# текст токена, начальная форма, часть речи, является ли стоп-словом
for token in doc:
    print(token.text, token.lemma_, token.pos_, token.is_stop)

# Построение дерева зависимостей
# (текст токена, тип зависимости(согласно Universal Dependency), корневое слово)

for token in doc:
    print(token.text, token.dep_, token.head)

# визуализации дерева зависимостей, а также распознанных сущностей
from spacy import displacy

displacy.render(doc, style='dep', jupyter=True)  # первые 10 doc[:10]

# для расшифровки названий тегов можно воспользоваться функций explain:
print(spacy.explain("AUX"))
print(spacy.explain("CCONJ"))

doc2 = nlp(
    "Меня зовут Иван. Сейчас я учусь в универститете и живу в Минске. Я учусь в БГТУ, начиная с 2018 года.")

for ent in doc2.ents:
    print(ent.text, ent.label_)
displacy.render(doc2, style='ent', jupyter=True)

print(spacy.explain("GPE"))

displacy.render(doc2[:], style='dep', jupyter=True)  # первые 10 doc[:10]
