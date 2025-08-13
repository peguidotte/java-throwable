# Throwable

## Error and Exception

- **Error:** Não podem ser capturados e tratados.
- **Exception:** Condições que podem ser capturadas e tratadas pelo programa.

### Exceptions
Podem ser checadas `checked` ou não checadas `unchecked`
- `checked`: Obrigatórios, Exceptions desse tipo precisam ser tratadas, se não ocorrerá erro de compilação.
- `unchecked`: Opcionais, podem ou não ser tratadas.

Para tratar **Exceptions**, usamos o bloco ``Try/Catch``
```
try {
    # do something
} catch(IOException e){
    # did ? if not, throw this exception
}
```
O `catch` **NUNCA** deve ser vazio.

Adicionalmente também existe a palavra ``finally``, tudo o que estiver dentro desse bloco é executado independente da resolução do bloco `try/catch`, ou seja, independente se deu erro ou não.
```
try {
    # do something
} catch(IOException e) {
    # did ? if not, throw this exception
} finally {
    # do something after everthing
}
```