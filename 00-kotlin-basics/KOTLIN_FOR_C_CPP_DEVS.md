# Kotlin for C / C++ Programmers (Fast Syntax Bridge)

If you already know **C or C++**, you already understand 90% of programming logic (loops, functions, structs/classes, pointers/references, inheritance). You just need to map the **Kotlin syntax** to what you already know!

---

## 1. Side-by-Side Syntax Translation (C/C++ → Kotlin)

| Concept | C / C++ | Kotlin | Key Difference to Remember |
|---|---|---|---|
| Constant / Read-only | `const int x = 5;` | `val x: Int = 5` (or `val x = 5`) | Type comes **after** the name with `:`. Semicolons `;` are optional! |
| Mutable variable | `int x = 5;` | `var x: Int = 5` | `val` = locked, `var` = changeable |
| Print with variables | `printf("%s: %d\n", name, x);` / `cout << name << ": " << x << endl;` | `println("$name: $x")` | Just put `$varName` or `${expr}` inside `"..."`! |
| Function | `int add(int a, int b) { return a + b; }` | `fun add(a: Int, b: Int): Int { return a + b }` | `fun` keyword; return type goes at the **end** after `:` |
| Void function | `void greet() { ... }` | `fun greet() { ... }` | No `void` needed (Kotlin's void is `Unit`, usually omitted) |
| Object instantiation | `Book b("Title");` or `new Book("Title")` | `val b = Book("Title")` | **No `new` keyword!** No manual `delete` (garbage collected!) |
| Dynamic array | `std::vector<int> v = {1, 2}; v.push_back(3);` | `val v = mutableListOf(1, 2); v.add(3)` | `listOf(...)` = read-only; `mutableListOf(...)` = resizable |
| Hash map | `std::unordered_map<string, int> m;` | `val m = mutableMapOf<String, Int>()` | Look up with `m["key"]` (returns nullable `Int?`) |
| `for` loop (range) | `for (int i = 0; i < 5; i++)` | `for (i in 0 until 5)` | `0..5` includes `5`; `0 until 5` stops at `4` |
| `for-each` loop | `for (const auto& x : vec)` | `for (x in list)` | Super clean! |
| `switch` statement | `switch (x) { case 1: ... break; default: ... }` | `when (x) { 1 -> ...; else -> ... }` | **No `break` needed!** `when` never falls through! |
| Ternary operator | `int m = (a > b) ? a : b;` | `val m = if (a > b) a else b` | No `? :` ternary — `if/else` itself returns a value! |
| Null pointer check | `if (ptr != nullptr) ptr->len();` | `ptr?.len()` | `?.` does the null check automatically! |
| Null fallback | `int n = ptr ? ptr->len() : 0;` | `val n = ptr?.len() ?: 0` | `?:` (Elvis) means "if null, use the right side" |
| Pointer dereference `->` | `obj->method()` vs `obj.method()` | Always `obj.method()` | Everything uses `.` — no `*` or `->` pointers! |

---

## 2. OOP Syntax: C++ → Kotlin (The Exact 4 Things That Trip People Up)

### Trap 1: `virtual` in C++ = `open` in Kotlin!
In C++, methods are non-virtual by default unless you write `virtual`.
In Kotlin, **BOTH classes AND methods are `final` by default** unless you write `open`!

| C++ | Kotlin |
|---|---|
| `class Animal { public: virtual void speak() {} };` | `open class Animal { open fun speak() {} }` |
| `class Dog : public Animal { void speak() override {} };` | `class Dog : Animal() { override fun speak() {} }` |

> [!TIP]
> Notice two tiny things in Kotlin:
> 1. You **must** write `override` on overridden methods (Kotlin won't compile without it).
> 2. When extending a class, you **must** call the parent constructor `Animal()` with parentheses!

### Trap 2: Pure Virtual Class in C++ = `interface` or `abstract class` in Kotlin
In C++, an interface is a class with all pure virtual functions (`virtual void draw() = 0;`).
In Kotlin, you have a dedicated `interface` keyword:
```kotlin
// C++: class Drawable { public: virtual void draw() = 0; };
interface Drawable {
    fun draw() // automatically abstract & public!
}

// Implementing an interface: NO parentheses () after Drawable!
class Circle : Drawable {
    override fun draw() = println("O")
}
```

### Trap 3: Constructors & Fields in One Line!
In C++, you write fields, then a constructor, then an initializer list:
```cpp
class Book {
private:
    std::string title;
public:
    Book(std::string title) : title(title) {}
};
```
In Kotlin, **putting `val` or `var` inside the constructor header creates the field AND initializes it in one line**:
```kotlin
class Book(private val title: String)
```
> [!IMPORTANT]
> **Watch carefully:**
> - `class Book(val title: String)` → `title` IS stored as a **property/field** on the class.
> - `class Book(title: String)` *(no `val`/`var`)* → `title` is ONLY a temporary constructor parameter (can only be used in `init` or property initializers, NOT inside methods later!).

### Trap 4: Type Checking (`dynamic_cast` in C++ = `is` in Kotlin)
In Kotlin, `if (item is Book)` checks the runtime type — and Kotlin automatically **smart-casts** `item` to `Book` inside that `if` block!
*(Remember for CMSC 23 though: using `is` checks in your own design is usually a **SOLID code smell** — prefer polymorphism!)*

---

## 3. Reading a Real Kotlin Pattern Line-by-Line (Zero Mystery!)

Here is a Decorator snippet with every single Kotlin keyword translated into C++ terms:

```kotlin
interface Sentence {                    // Pure virtual base class (no state, no constructor)
    fun render(): String                // Pure virtual public method returning std::string
}

class PlainSentence(                    // Concrete class (final by default)
    private val text: String            // private const std::string text; initialized by constructor
) : Sentence {                          // : public Sentence (no () because Sentence is an interface)
    override fun render(): String = text // "= text" is shorthand for "{ return text }"
}

abstract class SentenceDecorator(       // Abstract class (cannot instantiate directly)
    protected val wrapped: Sentence     // protected field holding ANY Sentence (polymorphic!)
) : Sentence                            // Realizes Sentence

class UppercaseDecorator(
    wrapped: Sentence                   // Constructor param passed straight up to parent constructor
) : SentenceDecorator(wrapped) {        // Calls superclass constructor SentenceDecorator(wrapped)
    override fun render(): String = wrapped.render().uppercase()
}
```

Once you read that mapping once, **every `.kt` file in this repository will feel as familiar as C++!**
