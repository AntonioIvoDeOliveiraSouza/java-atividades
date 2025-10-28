public class RelogioSimples {
    int hora;
    int minuto;
    int segundo;

    private void setTempoEmSegundos(int totalSegundos) {
        final int SEGUNDOS_POR_DIA = 86400;
        int segundosDoDia = ((totalSegundos % SEGUNDOS_POR_DIA) + SEGUNDOS_POR_DIA) % SEGUNDOS_POR_DIA;
        this.hora = segundosDoDia / 3600;
        int segundosRestantes = segundosDoDia % 3600;
        this.minuto = segundosRestantes / 60;
        this.segundo = segundosRestantes % 60;
    }
    public RelogioSimples() {
        this.setTempoEmSegundos(0);
    }
    public RelogioSimples(int hora, int minuto, int segundo) {
        int totalSegundos = (hora * 3600) + (minuto * 60) + segundo;
        this.setTempoEmSegundos(totalSegundos);
    }
    public RelogioSimples(int totalSegundos) {
        this.setTempoEmSegundos(totalSegundos);
    }

    public int emSegundos() {
        return (this.hora * 3600) + (this.minuto * 60) + this.segundo;
    }
    public void somarSegundos(int s) {
        int segundosAtuais = this.emSegundos();
        int novosSegundosTotais = segundosAtuais + s;
        this.setTempoEmSegundos(novosSegundosTotais);
    }
    public String formato24h() {
        return String.format("%02d:%02d:%02d", this.hora, this.minuto, this.segundo);
    }
    public String formato12h() {
        int hora12 = this.hora;
        String ampm = "AM";

        if (this.hora >= 12) {
            ampm = "PM";
        }

        if (this.hora == 0) {
            hora12 = 12;
        } else if (this.hora > 12) {
            hora12 = this.hora - 12;
        }
        return String.format("%02d:%02d:%02d %s", hora12, this.minuto, this.segundo, ampm);
    }
}