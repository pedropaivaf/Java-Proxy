# Controle de Acesso a Documentos

Sistema que intermedia o acesso a documentos corporativos, liberando leitura para todos mas restringindo edição ao perfil ADMIN.

## Domínio

Documentos corporativos podem ser lidos por qualquer usuário, mas só podem ser editados por administradores. Um LEITOR que tenta editar recebe negação sem que o documento real seja tocado.

## Padrão aplicado

**Proxy** — `DocumentoProxy` implementa a mesma interface `Documento` que `DocumentoReal`. Na leitura, delega diretamente. Na edição, verifica o perfil do `Usuario` antes de permitir: ADMIN passa, LEITOR é bloqueado (retorna `false`). O cliente sempre trabalha com a interface `Documento`, sem saber se está falando com o proxy ou com o real.

## Como rodar

```bash
cd Java-Proxy
mvn test
```

7 testes passando.

## Diagrama de classes

![Diagrama de Classes](DiagramaDeClasses.png)
