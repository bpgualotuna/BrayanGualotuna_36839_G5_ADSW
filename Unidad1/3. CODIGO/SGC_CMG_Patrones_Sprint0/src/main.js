const { Equipo } = require("./strategy/modelos");
const { Jornada, EstrategiaRoundRobin } = require("./strategy/EstrategiaFixture");
const { EventoPartido, ActaPartido } = require("./observer/ActaPartido");
const { TablaPosiciones, CredencialQR, Sancion, Arbitro, Pago, Auditoria } = require("./observer/Observadores");
const {
  ReporteEjecutivo,
  DecoradorSeccionDeportiva,
  DecoradorSeccionContable,
  DecoradorFormatoExportacion,
} = require("./decorator/Reportes");

// 1. PATRON STRATEGY (CU-03 / RF-10)
const equipos = [
  new Equipo(1, "Halcones CMG", "Azul"),
  new Equipo(2, "Tigres FC", "Rojo"),
  new Equipo(3, "Aguilas Norte", "Verde"),
  new Equipo(4, "Leones Sur", "Blanco"),
];
const jornada = new Jornada(1, 1, new EstrategiaRoundRobin());
const partidos = jornada.generarFixture(equipos);
console.log("[STRATEGY] Criterios:", jornada.estrategia.obtenerCriteriosDesempate());
for (const p of partidos) {
  console.log(`  Partido #${p.idPartido}: ${p.local.nombre} vs ${p.visitante.nombre}`);
}

// 2. PATRON OBSERVER (CU-06, CU-04, CU-07, CU-11 / RF-17, RF-11, RF-18)
const qr = new CredencialQR(101, "HASH-QR-101");
const tabla = new TablaPosiciones();
const sancion = new Sancion(qr);
const pago = new Pago(new Arbitro(1, "Carlos Mendez", 15));
const auditoria = new Auditoria();

const acta = new ActaPartido(501, "Halcones CMG", "Tigres FC");
acta.suscribir(tabla);
acta.suscribir(sancion);
acta.suscribir(pago);
acta.suscribir(auditoria);
acta.registrarEvento(new EventoPartido(1, 15, "GOL_LOCAL", "Gol de Halcones"));
acta.registrarEvento(new EventoPartido(2, 60, "ROJA", "Falta grave"));
acta.cerrarActa("Partido finalizado sin novedades adicionales.");

console.log(`\n[OBSERVER] Tabla PTS=${tabla.puntos} GD=${tabla.golDiferencia}`);
console.log(`[OBSERVER] Sancion=${sancion.estado} | QR vigente=${qr.vigente}`);
console.log(`[OBSERVER] Pago=${pago.concepto} $${pago.monto} (${pago.estado})`);
console.log(`[OBSERVER] Auditoria=${auditoria.bitacora[0]}`);

// 3. PATRON DECORATOR (CU-08 / RF-26, RF-27)
let reporte = new ReporteEjecutivo(1, "Campeonato CMG 2027");
reporte = new DecoradorSeccionDeportiva(reporte, tabla, sancion, true, true);
reporte = new DecoradorSeccionContable(reporte, pago, sancion, true);
reporte = new DecoradorFormatoExportacion(reporte, "PDF");

console.log(`\n[DECORATOR] Reporte generado (${reporte.exportar().length} bytes):`);
console.log(reporte.construirContenido());
