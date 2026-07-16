import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TestFirstMilestone } from './test-first-milestone';

describe('TestFirstMilestone', () => {
  let component: TestFirstMilestone;
  let fixture: ComponentFixture<TestFirstMilestone>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TestFirstMilestone],
    }).compileComponents();

    fixture = TestBed.createComponent(TestFirstMilestone);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
