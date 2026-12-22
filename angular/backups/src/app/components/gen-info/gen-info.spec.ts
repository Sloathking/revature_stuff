import { ComponentFixture, TestBed } from '@angular/core/testing';
import { GenInfo } from './gen-info';

describe('GenInfo', () => {
  let component: GenInfo;
  let fixture: ComponentFixture<GenInfo>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [GenInfo],
    }).compileComponents();

    fixture = TestBed.createComponent(GenInfo);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
