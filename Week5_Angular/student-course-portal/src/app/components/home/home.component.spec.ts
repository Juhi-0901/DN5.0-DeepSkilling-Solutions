import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HomeComponent } from './home.component';

describe('HomeComponent', () => {
  let component: HomeComponent;
  let fixture: ComponentFixture<HomeComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({ imports: [HomeComponent] }).compileComponents();
    fixture = TestBed.createComponent(HomeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => { expect(component).toBeTruthy(); });

  it('should increment views on button click', () => {
    const btn = fixture.nativeElement.querySelector('button');
    btn.click();
    fixture.detectChanges();
    expect(component.views).toBe(1);
  });

  it('should display notice after 5+ clicks', () => {
    for (let i = 0; i < 6; i++) component.incrementViews();
    fixture.detectChanges();
    const notice = fixture.nativeElement.querySelector('.notice');
    expect(notice).toBeTruthy();
    expect(notice.textContent).toContain('more than 5 times');
  });
});
