## UML

![](https://img.plantuml.biz/plantuml/png/bLHDJuD04BsJy1_sM6DwyCh1r6fhcgPD4-l5YnbWMiOkkxYxQApwtrrAWUMZ1pb0yjxCc_U6XOase4oUSj_plOY3rcmAccR2aFbYtxx7x7NDA2wU0IDXQaXl5GXDACpeAc2Xb1n1L6m2EhcNCHQKquJlEN0zak6Rs_BR37-1XADe1eCnYiBSo3djES5Dm9ui8FOLlvZUhLa3Eagp3-ki4PelNy_QBKCMNa7MWc8mi11awnx0eA4KQyR0d4H9W4k4gAC4mrpiXxtO4RfsibWzicuC8ys6mx7orer1I-jaBnLXAr0PiPkdgGqS8bEeQKi7B1fsN4BDQ9D7Xu79bSwM8jjLpnMGuia_gSR_vGKuAoY5_fU0jIEGxhhFXjUsj3TeHbMjZjgcWAPuJ40WRrGTZMUDYlLpk-zj1obnmlKGbzlsGIApufzInJq2Ko3UN-3vt8x7FxVEn-bxvV9wS77OBXGxvwXNq7xT9T_LFNC3PBdldkXfXJtKzoOeOllJ-GC0)

@startuml

class BasiEntity {
+ id    : int
+ isTransient(): boolean
+ hashCode(): int
+ equals(obj): boolean
}

class Zahlen {
+ attributoFiglia1: String
+ IBAN : String
}

class Event {
+ FK_Zahlen : int
+ FK_Map: int
+ dataIni : Datetime
+ dtaFin : Datatime
+ beschebung : String
}

class Maps{
+ IMG : String
+ totPlaz : int
}

class EventiKategorie {
+ FK_Event : int
+ FK_Kategorie :int
+ presiTiket : float
+ stuck : int
}

class KategoriTicket{
+ name : Stirng
+ beschebung : String
}


class MapTicket {
+ FK_Event : int
+ FK_Kategorie : int
+ preis : float
+ plaz : int
}

class Kassa {
+ preis : int
+ PreisBezhanel : float
}

class User {
+ name : String
+ familieName : String
+ userName : String
+ password : String
+ email : String
}


Zahlen --|> BasiEntity
Event --|> BasiEntity
Maps --|> BasiEntity
EventiKategorie --|> BasiEntity
KategoriTicket --|>  BasiEntity
MapTicket  --|>  BasiEntity
Kassa --|> BasiEntity
User --|> BasiEntity

@enduml