# Trocador — Minecraft Java 1.21.11 (Fabric)

Mod simples: quando uma bola de neve renomeada exatamente para **Trocador** acerta outro jogador, o lançador e o jogador atingido trocam de posição.

## Regras
- Só funciona quando a bola de neve acerta outro jogador.
- O nome deve ser exatamente `Trocador` (maiúsculas/minúsculas importam).
- A troca é executada no servidor. Em multiplayer, instale o mod no servidor; os jogadores podem usar clientes vanilla, embora todos precisem de Fabric se o servidor exigir isso por sua configuração.
- Não troca com mobs nem com o próprio lançador.

## Dependências
- Minecraft Java 1.21.11
- Fabric Loader 0.18.1 ou mais recente compatível
- Java 21

O mod não depende de Fabric API.

## Compilar
Com Gradle 8.14.3 instalado e Java 21:

```bash
gradle build
```

O arquivo compilado será criado em `build/libs/trocador-1.21.11-fabric-1.0.0.jar`.

## Instalar
Copie o `.jar` compilado para `.minecraft/mods` (ou para a pasta `mods` do servidor) e inicie com o perfil Fabric 1.21.11.
