import { I18n } from "i18n-js"
import hi from '../translations/Hindi.json';
import en from '../translations/English.json';

let i18n

export function initLocales(locale) {
  i18n = new I18n({ en, hi })
  i18n.defaultLocale = locale
  i18n.locale = locale
  console.log(`set locale: ${locale}`)
}

export function getTranslation(key) {
  console.log(`getting translation: ${key}`)
  if (i18n) {
    console.log(`locale => ${i18n.locale}`)
    const languageSpecificContents = i18n.translations[i18n.locale]
    for (const keyvaluepair of languageSpecificContents) {
      if (keyvaluepair[key]) {
        return keyvaluepair[key]
      }
    }
    console.log(`not found: ${key}`)
  } else {
    console.log(`i18 is not initialized`)
  }
  return key
}

export { en, hi }