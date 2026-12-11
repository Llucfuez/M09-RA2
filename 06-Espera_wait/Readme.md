1. S'atura ja que tots els assistents es queden esperant un wait() i ja no arriben mes notificacions, llavors es queden tots esperant a la notificacio, pero al no haber places mai arriba i es queden en espera

2. La linia que s'ha de canviar es sempre aquesta, que fara la probabilitat, canviant el valor per el percentatge que volem 
private static final int PROBABILITAT_RESERVA = 70;
Al haver un 70 percent les reserves es fan mes cops que les cancelacions, per tant tot es reserva abans i el programa acabara tambe abans

private static final int PROBABILITAT_RESERVA = 30;
Al reves pasa el contrari el programa trigara molt mes a acabar-se ja que hi hauran moltes mes cancelacions, pero en algun moment acabara, a mes el missarge de no ha pogut cancelar sortira molts mes cops

3. Amb un numero nomes podem saber quantes reserves hi ha, i no qui les a fet, aixo no ens deixaria veure si qui cancela la reserva en te una.