import {get} from '@loopback/rest';

export class HomeController {
   @get('/Home')
  hello(): string {
    return 'Hello world!';
  }
}
