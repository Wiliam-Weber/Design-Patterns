package observers;

import infra.Logger;

public class NotificacaoEmailObserver implements IClienteObserver {
    @Override
    public void atualizar(String evento) {
        Logger.getInstance().log("ENVIANDO E-MAIL: " + evento);
    }
}
