# Laboratory Work: Markdown Generator

## `Task_1_5_1`

### *Basic Element Examples*

Plain text  
**Bold text**  
*Italic text*  
~~Strikethrough text~~  
`System.out.println()`  
***~~All combined~~***  
**`final int x = 10`**

[GitHub](https://github.com)  
[**Important link**](https://nsu.ru)  
**[Bold outside](https://nsu.ru)**  
![cat gif](https://media1.tenor.com/m/y6Bn-sIeqZUAAAAd/hi-cat-discord-wave-hiii.gif)

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, Markdown!");
    }
}
```

```
gradle test
gradle javadoc
```

> First line of quote
> **Bold text inside quote**
> > Nested quote line
> > *Italic inside nested quote*
> [Quote with link](https://nsu.ru)

- First bullet item
- **Second bold bullet item**
- [Link in list](https://github.com)

1. Step one
2. Step two
3. `Step three with code`

- [x] Implement Element hierarchy
- [x] Write unit tests
- [ ] **Review generated output.md**

| Index | Random |
| -----:| ------ |
|     1 | 1      |
|     2 | 0      |
|     3 | **6**  |
|     4 | **8**  |
|     5 | 9      |

| Left   |   Center   | Right |
| ------ |:----------:| -----:|
| Item A |  *Middle*  |   100 |
| Item B | **Center** |  2500 |

Text(null): null  
Text.of(12345): 12345  
Text.of(null): null