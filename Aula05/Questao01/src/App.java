//01 - QUAL O 3º ELEMENTO DO PERCURSO
//EM-ORDEM?

//R: Começamos na raiz (2), mas precisamos visitar sua subárvore esquerda primeiro. Vamos para o nó (7).
//   Do nó (7), também vamos para a esquerda, para o nó (2)
//   O nó (2) não tem filhos à esquerda. Então, o visitamos. É o 1º elemento: 2.
//   Voltamos para o nó (7). Já visitamos a esquerda, então agora visitamos o próprio (7). É o 2º elemento: 7.
//   Agora vamos para a subárvore direita do (7), que começa no nó (6)
//   Do nó (6), vamos para a esquerda, para o nó (5).
//   O nó (5) não tem filhos à esquerda. Então, o visitamos. É o 3º elemento: 5.
//   Resultado:
//   O 3º elemento do percurso em-ordem é 5.