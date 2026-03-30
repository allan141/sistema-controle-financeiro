import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LancamentosList } from './lancamentos-list';

describe('LancamentosList', () => {
  let component: LancamentosList;
  let fixture: ComponentFixture<LancamentosList>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LancamentosList],
    }).compileComponents();

    fixture = TestBed.createComponent(LancamentosList);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
