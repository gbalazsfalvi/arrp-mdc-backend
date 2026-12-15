package hu.balazsfalvi.arrp.mdc.domain.email.content;

import hu.balazsfalvi.arrp.mdc.domain.email.MailSenderService;

public interface TemplateProcessor {
    MailContent process(MailSenderService.MailParameters mailParameters);
}
