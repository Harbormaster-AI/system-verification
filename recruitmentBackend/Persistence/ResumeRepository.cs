
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class ResumeRepository : IResumeRepository
{
    private readonly ApplicationDbContext _db;

    public ResumeRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Resume?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Resumes
            .Include(x => x.Candidate)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Resume>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Resumes
            .AsNoTracking()
            .Include(x => x.Candidate)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Resume resume, CancellationToken cancellationToken)
    {
        _db.Resumes.Add(resume);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Resume resume, CancellationToken cancellationToken)
    {
        _db.Resumes.Update(resume);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Resume resume, CancellationToken cancellationToken)
    {
        _db.Resumes.Remove(resume);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToExperiencesAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.WorkExperiences
            .Where(workExperience =>
                request.ChildIds.Contains(workExperience.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    workExperience =>
                        EF.Property<Guid?>(
                            workExperience,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromExperiencesAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.WorkExperiences
            .Where(workExperience =>
                request.ChildIds.Contains(workExperience.Id) &&
                EF.Property<Guid?>(
                    workExperience,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    workExperience =>
                        EF.Property<Guid?>(
                            workExperience,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToEducationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Educations
            .Where(education =>
                request.ChildIds.Contains(education.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    education =>
                        EF.Property<Guid?>(
                            education,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromEducationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Educations
            .Where(education =>
                request.ChildIds.Contains(education.Id) &&
                EF.Property<Guid?>(
                    education,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    education =>
                        EF.Property<Guid?>(
                            education,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToCertificationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Certifications
            .Where(certification =>
                request.ChildIds.Contains(certification.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    certification =>
                        EF.Property<Guid?>(
                            certification,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromCertificationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Certifications
            .Where(certification =>
                request.ChildIds.Contains(certification.Id) &&
                EF.Property<Guid?>(
                    certification,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    certification =>
                        EF.Property<Guid?>(
                            certification,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToSkillsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Skills
            .Where(skill =>
                request.ChildIds.Contains(skill.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    skill =>
                        EF.Property<Guid?>(
                            skill,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromSkillsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Skills
            .Where(skill =>
                request.ChildIds.Contains(skill.Id) &&
                EF.Property<Guid?>(
                    skill,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    skill =>
                        EF.Property<Guid?>(
                            skill,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
