//02 - QUAL O 5º ELEMENTO DO PERCURSO
//PÓS-ORDEM?

//R: Começamos na raiz (2). 
//   Vamos para a subárvore esquerda, no nó (7).
//   Do nó (7), vamos para a esquerda, no nó (2).
//   O nó (2) não tem filhos. Então, o visitamos. É o 1º elemento: 2.
//   Voltamos ao (7) e agora vamos para sua direita, no nó (6).
//   Do nó (6), vamos para a esquerda, no nó (5).
//   O nó (5) não tem filhos. O visitamos. É o 2º elemento: 5.
//   Voltamos ao (6) e vamos para a direita, no nó (11).
//   O nó (11) não tem filhos. O visitamos. É o 3º elemento: 11.
//   Voltamos ao (6). Como já visitamos a esquerda e a direita, visitamos o próprio (6). É o 4º elemento: 6.
//   Voltamos ao (7). Já visitamos a esquerda (2) e a direita (6 e seus filhos). Agora visitamos o (7). É o 5º elemento: 7.
//   Resultado:
//   O 5º elemento do percurso pós-ordem é 7.