import { Dose } from "./dose"

export class Presciption {
    presciptionid:any
    presciptiondate:any
    appointmentid:any
    doses:Dose[] | undefined
    instructions:any
}
