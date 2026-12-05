
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class DepartmentRepository : IDepartmentRepository
{
    private readonly ApplicationDbContext _db;

    public DepartmentRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Department?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Departments
            .Include(x => x.Organization)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Department>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Departments
            .AsNoTracking()
            .Include(x => x.Organization)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Department department, CancellationToken cancellationToken)
    {
        _db.Departments.Add(department);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Department department, CancellationToken cancellationToken)
    {
        _db.Departments.Update(department);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Department department, CancellationToken cancellationToken)
    {
        _db.Departments.Remove(department);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToHiringManagersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.HiringManagers
            .Where(hiringManager =>
                request.ChildIds.Contains(hiringManager.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    hiringManager =>
                        EF.Property<Guid?>(
                            hiringManager,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromHiringManagersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.HiringManagers
            .Where(hiringManager =>
                request.ChildIds.Contains(hiringManager.Id) &&
                EF.Property<Guid?>(
                    hiringManager,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    hiringManager =>
                        EF.Property<Guid?>(
                            hiringManager,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToRecruitersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Recruiters
            .Where(recruiter =>
                request.ChildIds.Contains(recruiter.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    recruiter =>
                        EF.Property<Guid?>(
                            recruiter,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromRecruitersAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Recruiters
            .Where(recruiter =>
                request.ChildIds.Contains(recruiter.Id) &&
                EF.Property<Guid?>(
                    recruiter,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    recruiter =>
                        EF.Property<Guid?>(
                            recruiter,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToEmployeesAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Employees
            .Where(employee =>
                request.ChildIds.Contains(employee.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    employee =>
                        EF.Property<Guid?>(
                            employee,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromEmployeesAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Employees
            .Where(employee =>
                request.ChildIds.Contains(employee.Id) &&
                EF.Property<Guid?>(
                    employee,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    employee =>
                        EF.Property<Guid?>(
                            employee,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToJobRequisitionsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobRequisitions
            .Where(jobRequisition =>
                request.ChildIds.Contains(jobRequisition.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobRequisition =>
                        EF.Property<Guid?>(
                            jobRequisition,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromJobRequisitionsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobRequisitions
            .Where(jobRequisition =>
                request.ChildIds.Contains(jobRequisition.Id) &&
                EF.Property<Guid?>(
                    jobRequisition,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobRequisition =>
                        EF.Property<Guid?>(
                            jobRequisition,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
