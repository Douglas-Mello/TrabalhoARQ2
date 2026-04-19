ULA Compiler 🕹️
Este é um Montador (Assembler) desenvolvido em Java para traduzir instruções simbólicas em código hexadecimal, que serve de entrada para uma ULA (Unidade Lógica e Aritmética) programada em Arduino (C++).

🛠️ Como funciona
Entrada (.ula): Arquivo com comandos como X=A; Y=3; W=AoB;.

Processamento: O código Java valida a sintaxe e mapeia os mnemônicos para Opcodes.

Saída (.hex): Um arquivo formatado (ex: A3E) pronto para ser processado pelo Arduino.

